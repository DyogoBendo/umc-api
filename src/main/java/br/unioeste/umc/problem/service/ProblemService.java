package br.unioeste.umc.problem.service;

import br.unioeste.umc.problem.domain.entity.Problem;
import br.unioeste.umc.problem.repository.ProblemRepository;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProblemService {
    private final ProblemRepository repository;

    public List<Problem> findAll() {
        return repository.findAll();
    }

    public void save(Problem problem) {
        repository.save(problem);
    }
}
