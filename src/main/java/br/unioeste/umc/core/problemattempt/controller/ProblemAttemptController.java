package br.unioeste.umc.core.problemattempt.controller;

import br.unioeste.umc.core.platform.service.PlatformService;
import br.unioeste.umc.core.problem.service.ProblemService;
import br.unioeste.umc.core.problemattempt.domain.dto.ProblemAttemptFilterDTO;
import br.unioeste.umc.core.problemattempt.domain.entity.ProblemAttempt;
import br.unioeste.umc.core.problemattempt.service.ProblemAttemptService;
import br.unioeste.umc.core.problemset.service.ProblemSetService;
import br.unioeste.umc.common.utils.HttpUtils;
import br.unioeste.umc.core.topic.domain.entity.Topic;
import br.unioeste.umc.core.topic.service.TopicService;
import lombok.AllArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping("/problem-attempt")
@AllArgsConstructor
public class ProblemAttemptController {
    private final ProblemAttemptService problemAttemptService;
    private final ProblemService problemService;
    private final ProblemSetService problemSetService;
    private final PlatformService platformService;
    private final TopicService topicService;

    @GetMapping
    public ResponseEntity<List<ProblemAttempt>> list(ProblemAttemptFilterDTO filterDTO) {
        Specification<ProblemAttempt> problemAttemptSpecification = problemAttemptService.getSpecification(filterDTO);
        List<ProblemAttempt> problemAttempts = problemAttemptService.list(problemAttemptSpecification);
        return ResponseEntity.ok(problemAttempts);
    }

    @PostMapping
    public ResponseEntity<ProblemAttempt> create(UriComponentsBuilder uriComponentsBuilder, @RequestBody ProblemAttempt problemAttempt) {
        if(problemAttempt.getPlatform().getId() == null){
            platformService.save(problemAttempt.getPlatform());
        }
        if (problemAttempt.getProblem().getId() == null){
            if(problemAttempt.getProblem().getProblemSet().getId() == null){
                problemSetService.save(problemAttempt.getProblem().getProblemSet());
            }
            problemService.save(problemAttempt.getProblem());
        }

        for (Topic topic : problemAttempt.getTopics()) if (topic.getId() == null) topicService.save(topic);

        problemAttemptService.save(problemAttempt);
        return ResponseEntity.created(HttpUtils.getCreatedPath(uriComponentsBuilder)).body(problemAttempt);
    }


}
