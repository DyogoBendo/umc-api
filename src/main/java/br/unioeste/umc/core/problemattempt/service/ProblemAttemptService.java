package br.unioeste.umc.core.problemattempt.service;

import br.unioeste.umc.core.problemattempt.domain.entity.ProblemAttempt;
import br.unioeste.umc.core.problemattempt.repository.ProblemAttemptRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProblemAttemptService {
    private final ProblemAttemptRepository problemAttemptRepository;

    public List<ProblemAttempt> findAll() {
        return problemAttemptRepository.findAll();
    }

    public void save(ProblemAttempt problemAttempt) {
        problemAttemptRepository.save(problemAttempt);
    }
}
