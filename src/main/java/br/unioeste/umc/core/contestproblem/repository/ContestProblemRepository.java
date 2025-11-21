package br.unioeste.umc.core.contestproblem.repository;

import br.unioeste.umc.core.contestproblem.domain.entity.ContestProblem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface ContestProblemRepository extends JpaRepository<ContestProblem, Long>, JpaSpecificationExecutor<ContestProblem> {
}
