package br.unioeste.umc.core.competition.controller;

import br.unioeste.umc.core.competition.domain.dto.CompetitionDTO;
import br.unioeste.umc.core.competition.domain.dto.CompetitionFormDTO;
import br.unioeste.umc.core.competition.domain.dto.CompetitorRankDTO;
import br.unioeste.umc.core.competition.domain.entity.Competition;
import br.unioeste.umc.core.competition.mapper.CompetitionFormDTOMapper;
import br.unioeste.umc.core.competition.service.CompetitionService;
import br.unioeste.umc.core.competitionentrytype.domain.entity.CompetitionEntryType;
import br.unioeste.umc.core.competitionentrytype.service.CompetitionEntryTypeService;
import br.unioeste.umc.core.competitor.domain.entity.Competitor;
import br.unioeste.umc.core.problem.domain.dto.ProblemFilterDTO;
import br.unioeste.umc.core.problemattempt.domain.dto.ProblemAttemptFilterDTO;
import br.unioeste.umc.core.problemattempt.domain.entity.ProblemAttempt;
import br.unioeste.umc.core.problemattempt.service.ProblemAttemptService;
import lombok.AllArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@RestController
@RequestMapping("/competition")
@AllArgsConstructor
public class CompetitionController {
    private final CompetitionService competitionService;
    private final CompetitionEntryTypeService competitionEntryTypeService;
    private final ProblemAttemptService problemAttemptService;

    @GetMapping("/{id}")
    public ResponseEntity<CompetitionDTO> get(@PathVariable Long id){
        Competition competition = competitionService.findByIdOrNull(id);
        if(competition == null) return ResponseEntity.notFound().build();

        List<CompetitionEntryType> competitionEntryTypes = competitionEntryTypeService.findByCompetition(competition);

        List<CompetitorRankDTO> competitorRankDTOS = new ArrayList<>();
        for (Competitor competitor : competition.getMembers()){
            ProblemAttemptFilterDTO filterDTO = new ProblemAttemptFilterDTO();
            filterDTO.setCompetitorId(competitor.getId());
            filterDTO.setStartDate(competition.getStartDate());
            filterDTO.setEndDate(competition.getEndDate());

            Specification<ProblemAttempt> problemAttemptSpecification = problemAttemptService.getSpecification(filterDTO);
            List<ProblemAttempt> competitorAttempts = problemAttemptService.list(problemAttemptSpecification);
            Double score = 0d;
            for(CompetitionEntryType competitionEntryType : competitionEntryTypes){
                for (ProblemAttempt problemAttempt : competitorAttempts){
                    score += competitionService.calculateScore(problemAttempt, competitionEntryType);
                }
            }
            CompetitorRankDTO competitorRankDTO = new CompetitorRankDTO();
            competitorRankDTO.setCompetitor(competitor);
            competitorRankDTO.setScore(score.longValue());
            competitorRankDTO.setSolvedProblems(competitorAttempts.size());
            competitorRankDTOS.add(competitorRankDTO);
        }

        competitorRankDTOS.sort(Comparator.comparing(CompetitorRankDTO::getScore).reversed());

        CompetitionDTO competitionDTO = new CompetitionDTO();
        competitionDTO.setId(competition.getId());
        competitionDTO.setName(competition.getName());
        competitionDTO.setStartDate(competition.getStartDate());
        competitionDTO.setEndDate(competition.getEndDate());
        competitionDTO.setRank(competitorRankDTOS);
        competitionDTO.setCompetitionEntryTypes(competitionEntryTypes);

        return ResponseEntity.ok(competitionDTO);
    }

    @PostMapping
    public ResponseEntity<Competition> create(@RequestBody CompetitionFormDTO formDTO){
        Competition competition = CompetitionFormDTOMapper.convert(formDTO);

        competitionService.save(competition);

        for (CompetitionEntryType competitionEntryType : formDTO.getEntryTypes()){
            competitionEntryType.setCompetition(competition);
            competitionEntryTypeService.save(competitionEntryType);
        }

        return ResponseEntity.ok(competition);
    }

    @GetMapping
    public ResponseEntity<List<Competition>> list(){
        return ResponseEntity.ok(competitionService.list());
    }

    @PostMapping("/{id}/join")
    public ResponseEntity<Void>  join(@AuthenticationPrincipal Competitor competitor, @PathVariable Long id){
        Competition competition = competitionService.findByIdOrNull(id);
        if(competition == null) return ResponseEntity.notFound().build();
        competition.getMembers().add(competitor);
        competitionService.save(competition);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/leave")
    public ResponseEntity<Void>  leave(@AuthenticationPrincipal Competitor competitor, @PathVariable Long id){
        Competition competition = competitionService.findByIdOrNull(id);
        if(competition == null) return ResponseEntity.notFound().build();
        competition.getMembers().remove(competitor);
        competitionService.save(competition);
        return ResponseEntity.ok().build();
    }

}
