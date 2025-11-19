package br.unioeste.umc.core.topic.service;

import br.unioeste.umc.core.topic.domain.entity.Topic;
import br.unioeste.umc.core.topic.repository.TopicRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class TopicService {
    private final TopicRepository topicRepository;

    public void saveAll(List<Topic> topics) {
        topicRepository.saveAll(topics);
    }

    public void save(Topic topic) {
        topicRepository.save(topic);
    }

    public List<Topic> findAll() {
        return topicRepository.findAll();
    }
}
