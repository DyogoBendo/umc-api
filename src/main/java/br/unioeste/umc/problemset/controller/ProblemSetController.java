package br.unioeste.umc.problemset.controller;

import br.unioeste.umc.problemset.domain.entity.ProblemSet;
import br.unioeste.umc.problemset.service.ProblemSetService;
import br.unioeste.umc.utils.HttpUtils;
import lombok.AllArgsConstructor;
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
    public ResponseEntity<List<ProblemSet>> list(){
        return ResponseEntity.ok(problemSetService.findAll());
    }

    @PostMapping
    public ResponseEntity<ProblemSet> create(@RequestBody ProblemSet problemSet, UriComponentsBuilder uriComponentsBuilder){

        problemSetService.save(problemSet);
        return ResponseEntity.created(HttpUtils.getCreatedPath(uriComponentsBuilder)).body(problemSet);
    }
}
