package br.unioeste.umc.problemset.service;

import br.unioeste.umc.problemset.domain.entity.ProblemSet;
import br.unioeste.umc.problemset.repository.ProblemSetRepository;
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
}
