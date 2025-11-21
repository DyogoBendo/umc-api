package br.unioeste.umc.core.contestparticipation.controller;

import br.unioeste.umc.core.contest.service.ContestService;
import br.unioeste.umc.core.contestparticipation.domain.dto.ContestParticipationFormDTO;
import br.unioeste.umc.core.contestparticipation.domain.entity.ContestParticipation;
import br.unioeste.umc.core.contestparticipation.mapper.ContestParticipationFormDTOMapper;
import br.unioeste.umc.core.contestparticipation.service.ContestParticipationService;
import br.unioeste.umc.core.platform.service.PlatformService;
import br.unioeste.umc.core.problem.domain.entity.Problem;
import br.unioeste.umc.core.problem.service.ProblemService;
import br.unioeste.umc.core.problemattempt.domain.entity.ProblemAttempt;
import br.unioeste.umc.core.problemattempt.service.ProblemAttemptService;
import br.unioeste.umc.core.problemset.domain.entity.ProblemSet;
import br.unioeste.umc.core.problemset.service.ProblemSetService;
import br.unioeste.umc.core.topic.domain.entity.Topic;
import br.unioeste.umc.core.topic.service.TopicService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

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
    @PostMapping
    public ResponseEntity<ContestParticipation> create(ContestParticipationFormDTO formDTO){
        if(formDTO.getContest().getId() == null){
            contestService.save(formDTO.getContest());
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

            for (Topic topic : problemAttempt.getTopics()) if (topic.getId() == null) topicService.save(topic);

            problemAttempt.setPlatform(formDTO.getPlatform());
            problemAttempt.setContestParticipation(contestParticipation);
            problemAttemptService.save(problemAttempt);
        }

        return ResponseEntity.ok(contestParticipation);

    }
}
