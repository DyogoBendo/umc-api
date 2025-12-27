package br.unioeste.umc.core.contest.controller;

import br.unioeste.umc.core.contest.domain.dto.ContestFilterDTO;
import br.unioeste.umc.core.contest.domain.dto.ContestWithProblemsDTO;
import br.unioeste.umc.core.contest.domain.entity.Contest;
import br.unioeste.umc.core.contest.mapper.ContestWithProblemsDTOMapper;
import br.unioeste.umc.core.contest.service.ContestService;
import br.unioeste.umc.core.contestproblem.domain.dto.ContestProblemDTO;
import br.unioeste.umc.core.contestproblem.domain.dto.ContestProblemFilterDTO;
import br.unioeste.umc.core.contestproblem.domain.entity.ContestProblem;
import br.unioeste.umc.core.contestproblem.mapper.ContestProblemDTOMapper;
import br.unioeste.umc.core.contestproblem.service.ContestProblemService;
import lombok.AllArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contest")
@AllArgsConstructor
public class ContestController {
    private final ContestService contestService;
    private final ContestProblemService contestProblemService;

    @GetMapping("/{id}")
    public ResponseEntity<ContestWithProblemsDTO> get(@PathVariable Long id){
        Contest contest = contestService.findByIdOrNull(id);
        if(contest == null) return ResponseEntity.notFound().build();

        Specification<ContestProblem> contestProblemSpecification = contestProblemService.getSpecification(new ContestProblemFilterDTO(id));
        List<ContestProblem> contestProblems = contestProblemService.list(contestProblemSpecification);
        List<ContestProblemDTO> contestProblemDTOS = ContestProblemDTOMapper.convert(contestProblems);

        ContestWithProblemsDTO contestWithProblemsDTO = ContestWithProblemsDTOMapper.convert(contest, contestProblemDTOS);

        return ResponseEntity.ok(contestWithProblemsDTO);
    }

    @GetMapping
    public ResponseEntity<List<Contest>> list(ContestFilterDTO filterDTO){
        Specification<Contest> contestSpecification = contestService.getSpecification(filterDTO);
        List<Contest> contests = contestService.list(contestSpecification);
        return ResponseEntity.ok(contests);
    }
}
