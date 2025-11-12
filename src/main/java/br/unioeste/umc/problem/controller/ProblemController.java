package br.unioeste.umc.problem.controller;

import br.unioeste.umc.problem.domain.entity.Problem;
import br.unioeste.umc.problem.service.ProblemService;
import br.unioeste.umc.problemset.service.ProblemSetService;
import br.unioeste.umc.utils.HttpUtils;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping("/problem")
@AllArgsConstructor
public class ProblemController {
    private final ProblemService problemService;

    @GetMapping
    public ResponseEntity<List<Problem>> list(){
        return ResponseEntity.ok(problemService.findAll());
    }

    @PostMapping
    public ResponseEntity<Problem> save(UriComponentsBuilder uriComponentsBuilder, @RequestBody Problem problem){
        problemService.save(problem);
        return ResponseEntity.created(HttpUtils.getCreatedPath(uriComponentsBuilder)).body(problem);
    }
}
