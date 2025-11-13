package br.unioeste.umc.core.problemset.service;

import br.unioeste.umc.core.problemset.domain.entity.ProblemSet;
import br.unioeste.umc.core.problemset.repository.ProblemSetRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProblemSetService {
    private final ProblemSetRepository repository;

    public List<ProblemSet> findAll() {
        return repository.findAll();
    }

    public void save(ProblemSet problemSet){
        repository.save(problemSet);
    }

    public ProblemSet findById(Long id){
        return repository.findById(id).orElse(null);
    }
}
