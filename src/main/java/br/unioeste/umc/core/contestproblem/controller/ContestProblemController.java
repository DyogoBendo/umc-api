package br.unioeste.umc.core.contestproblem.controller;

import br.unioeste.umc.core.contestproblem.domain.dto.ContestProblemFilterDTO;
import br.unioeste.umc.core.contestproblem.domain.entity.ContestProblem;
import br.unioeste.umc.core.contestproblem.service.ContestProblemService;
import lombok.AllArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/contest-problem")
@AllArgsConstructor
public class ContestProblemController {
    private final ContestProblemService contestProblemService;

    @GetMapping
    public ResponseEntity<List<ContestProblem>> list(ContestProblemFilterDTO filterDTO){
        Specification<ContestProblem> contestProblemSpecification = contestProblemService.getSpecification(filterDTO);
        List<ContestProblem> contestProblems = contestProblemService.list(contestProblemSpecification);
        return ResponseEntity.ok(contestProblems);
    }
}
