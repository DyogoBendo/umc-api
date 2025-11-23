package br.unioeste.umc.core.contestparticipation.controller;

import br.unioeste.umc.core.contest.service.ContestService;
import br.unioeste.umc.core.contestparticipation.domain.dto.ContestParticipationFormDTO;
import br.unioeste.umc.core.contestparticipation.domain.entity.ContestParticipation;
import br.unioeste.umc.core.contestparticipation.mapper.ContestParticipationFormDTOMapper;
import br.unioeste.umc.core.contestparticipation.service.ContestParticipationService;
import br.unioeste.umc.core.contestproblem.domain.entity.ContestProblem;
import br.unioeste.umc.core.contestproblem.service.ContestProblemService;
import br.unioeste.umc.core.platform.service.PlatformService;
import br.unioeste.umc.core.problem.domain.entity.Problem;
import br.unioeste.umc.core.problem.service.ProblemService;
import br.unioeste.umc.core.problemattempt.domain.entity.ProblemAttempt;
import br.unioeste.umc.core.problemattempt.service.ProblemAttemptService;
import br.unioeste.umc.core.problemset.domain.entity.ProblemSet;
import br.unioeste.umc.core.problemset.service.ProblemSetService;
import br.unioeste.umc.core.topic.domain.entity.Topic;
import br.unioeste.umc.core.topic.service.TopicService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/contest-participation")
@AllArgsConstructor
public class ContestParticipationController {
    private final ContestParticipationService contestParticipationService;
    private final ContestService contestService;
    private final ProblemService problemService;
    private final ProblemSetService problemSetService;
    private final ProblemAttemptService problemAttemptService;
    private final TopicService topicService;
    private final PlatformService platformService;
    private final ContestProblemService contestProblemService;

    @PostMapping
    @Transactional
    public ResponseEntity<ContestParticipation> create(@RequestBody ContestParticipationFormDTO formDTO){

        boolean createdContest = false;
        if(formDTO.getContest().getId() == null){
            contestService.save(formDTO.getContest());
            createdContest = true;
        }

        if(formDTO.getPlatform().getId() == null){
            platformService.save(formDTO.getPlatform());
        }

        ContestParticipation contestParticipation = ContestParticipationFormDTOMapper.convert(formDTO);
        contestParticipationService.save(contestParticipation);

        ProblemSet defaultProblemSet = new ProblemSet();
        defaultProblemSet.setName(contestParticipation.getContest().getTitle());

        for (ProblemAttempt problemAttempt : formDTO.getProblemAttempts()){
            if (problemAttempt.getProblem().getProblemSet() != null) defaultProblemSet = problemAttempt.getProblem().getProblemSet();
        }

        Map<String, Long> createdProblemSets = new HashMap<>();
        List<ContestProblem> contestProblems = new ArrayList<>();

        int pos = 0;
        for (ProblemAttempt problemAttempt : formDTO.getProblemAttempts()){
            if (problemAttempt.getProblem().getProblemSet() == null){
                problemAttempt.getProblem().setProblemSet(defaultProblemSet);
            }
            if(problemAttempt.getProblem().getProblemSet().getId() == null){
                Long id = createdProblemSets.get(problemAttempt.getProblem().getProblemSet().getName());
                problemAttempt.getProblem().getProblemSet().setId(id);
                problemSetService.save(problemAttempt.getProblem().getProblemSet());
                createdProblemSets.put(problemAttempt.getProblem().getProblemSet().getName(), problemAttempt.getProblem().getProblemSet().getId());
            }

            if(problemAttempt.getProblem().getId() == null){
                problemService.save(problemAttempt.getProblem());
            }

            if(createdContest){
                ContestProblem contestProblem = new ContestProblem();
                contestProblem.setContest(formDTO.getContest());
                contestProblem.setProblem(problemAttempt.getProblem());
                contestProblem.setPosition(pos);
                contestProblems.add(contestProblem);
            }

            for (Topic topic : problemAttempt.getTopics()) if (topic.getId() == null) topicService.save(topic);

            problemAttempt.setPlatform(formDTO.getPlatform());
            problemAttempt.setContestParticipation(contestParticipation);
            problemAttempt.setDate(formDTO.getDate());
            problemAttempt.setLink(formDTO.getLink());
            problemAttempt.setEntryType(formDTO.getEntryType());
            problemAttemptService.save(problemAttempt);
            pos++;
        }

        if(createdContest) contestProblemService.saveAll(contestProblems);

        return ResponseEntity.ok(contestParticipation);
    }

    @GetMapping
    public ResponseEntity<List<ContestParticipation>> list(){
        List<ContestParticipation> contestParticipations = contestParticipationService.findAll();
        return ResponseEntity.ok(contestParticipations);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContestParticipation> getById(@PathVariable Long id ){
        ContestParticipation contestParticipation = contestParticipationService.findByIdOrNull(id);
        if(contestParticipation == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(contestParticipation);
    }
}
