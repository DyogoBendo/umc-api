package br.unioeste.umc.core.competitor.service;

import br.unioeste.umc.core.competitor.domain.entity.Competitor;
import br.unioeste.umc.core.competitor.repository.CompetitorRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CompetitorService {
    private final CompetitorRepository competitorRepository;

    public List<Competitor> findAll() {
        return competitorRepository.findAll();
    }

    public void save(Competitor competitor){
        competitorRepository.save(competitor);
    }
}
