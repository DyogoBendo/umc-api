package br.unioeste.umc.core.problemset.repository;

import br.unioeste.umc.core.problemset.domain.entity.ProblemSet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface ProblemSetRepository extends JpaRepository<ProblemSet, Long>, JpaSpecificationExecutor<ProblemSet> {
}
