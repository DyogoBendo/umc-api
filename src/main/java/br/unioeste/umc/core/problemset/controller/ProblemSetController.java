package br.unioeste.umc.core.problemset.controller;

import br.unioeste.umc.core.problemset.domain.dto.ProblemSetFilterDTO;
import br.unioeste.umc.core.problemset.domain.entity.ProblemSet;
import br.unioeste.umc.core.problemset.service.ProblemSetService;
import br.unioeste.umc.common.utils.HttpUtils;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping("/problem-set")
@AllArgsConstructor
public class ProblemSetController {
    private final ProblemSetService  problemSetService;

    @GetMapping
    public ResponseEntity<List<ProblemSet>> list(ProblemSetFilterDTO filterDTO){
        Specification<ProblemSet> problemSetSpecification = problemSetService.getSpecification(filterDTO);
        return ResponseEntity.ok(problemSetService.list(problemSetSpecification));
    }

    @PostMapping
    public ResponseEntity<ProblemSet> create(@RequestBody ProblemSet problemSet, UriComponentsBuilder uriComponentsBuilder){

        problemSetService.save(problemSet);
        return ResponseEntity.created(HttpUtils.getCreatedPath(uriComponentsBuilder)).body(problemSet);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProblemSet> get(@PathVariable Long id){
        ProblemSet problemSet =  problemSetService.findById(id);
        if(problemSet == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(problemSet);
    }
}
