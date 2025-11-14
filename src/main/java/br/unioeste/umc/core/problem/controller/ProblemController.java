package br.unioeste.umc.core.problem.controller;

import br.unioeste.umc.common.specification.SpecificationHelper;
import br.unioeste.umc.core.problem.domain.dto.ProblemCreateDTO;
import br.unioeste.umc.core.problem.domain.dto.ProblemFilterDTO;
import br.unioeste.umc.core.problem.domain.entity.Problem;
import br.unioeste.umc.core.problem.service.ProblemService;
import br.unioeste.umc.core.problem.service.mapper.ProblemCreateDTOMapper;
import br.unioeste.umc.core.problemset.domain.entity.ProblemSet;
import br.unioeste.umc.core.problemset.service.ProblemSetService;
import br.unioeste.umc.common.utils.HttpUtils;
import lombok.AllArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping("/problem")
@AllArgsConstructor
public class ProblemController {
    private final ProblemService problemService;
    private final ProblemSetService problemSetService;

    @GetMapping
    public ResponseEntity<List<Problem>> list(ProblemFilterDTO filterDTO){
        Specification<Problem> specification = problemService.getSpecification(filterDTO);
        return ResponseEntity.ok(problemService.list(specification));
    }

    @PostMapping
    public ResponseEntity<Problem> create(UriComponentsBuilder uriComponentsBuilder, @RequestBody ProblemCreateDTO problemCreateDTO){
        ProblemSet problemSet = problemSetService.findById(problemCreateDTO.getProblemSetId());
        if(problemSet == null) return ResponseEntity.notFound().build();
        Problem problem = ProblemCreateDTOMapper.convert(problemCreateDTO, problemSet);
        problemService.save(problem);
        return ResponseEntity.created(HttpUtils.getCreatedPath(uriComponentsBuilder)).body(problem);
    }
}
