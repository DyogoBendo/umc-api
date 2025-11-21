package br.unioeste.umc.core.contest.service;

import br.unioeste.umc.core.contest.domain.entity.Contest;
import br.unioeste.umc.core.contest.repository.ContestRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ContestService {
    private final ContestRepository contestRepository;

    public Contest findByIdOrNull(Long id){
        return contestRepository.findById(id).orElse(null);
    }

    public void save(Contest contest){
        contestRepository.save(contest);
    }

    public List<Contest> findAll(){
        return contestRepository.findAll();
    }
}
