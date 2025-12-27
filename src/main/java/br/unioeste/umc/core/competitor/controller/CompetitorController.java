package br.unioeste.umc.core.competitor.controller;

import br.unioeste.umc.core.competitor.domain.entity.Competitor;
import br.unioeste.umc.core.competitor.service.CompetitorService;
import br.unioeste.umc.common.utils.HttpUtils;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping("/competitor")
@AllArgsConstructor
public class CompetitorController {
    private final CompetitorService competitorService;

    @GetMapping
    public ResponseEntity<List<Competitor>> list(){
        return ResponseEntity.ok(competitorService.findAll());
    }

    @PostMapping
    public ResponseEntity<Competitor> create(UriComponentsBuilder uriComponentsBuilder, @RequestBody Competitor competitor){
        competitorService.save(competitor);
        return ResponseEntity.created(HttpUtils.getCreatedPath(uriComponentsBuilder)).body(competitor);
    }
}
