package br.unioeste.umc.core.topic.controller;

import br.unioeste.umc.core.topic.domain.entity.Topic;
import br.unioeste.umc.core.topic.service.TopicService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/topic")
@AllArgsConstructor
public class TopicController {
    private final TopicService topicService;

    @GetMapping
    public ResponseEntity<List<Topic>> list(){
        List<Topic> topics = topicService.findAll();
        return ResponseEntity.ok(topics);
    }
}
