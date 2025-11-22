package br.unioeste.umc.core.problemattempt.repository;

import br.unioeste.umc.core.problemattempt.domain.entity.ProblemAttempt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ProblemAttemptRepository extends JpaRepository<ProblemAttempt, Long>, JpaSpecificationExecutor<ProblemAttempt> {
}
