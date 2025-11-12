package br.unioeste.umc.problemset.repository;

import br.unioeste.umc.problemset.domain.entity.ProblemSet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProblemSetRepository extends JpaRepository<ProblemSet, Long> {
}
