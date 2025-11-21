package br.unioeste.umc.core.contestparticipation.repository;

import br.unioeste.umc.core.contestparticipation.domain.entity.ContestParticipation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface ContestParticipationRepository extends JpaRepository<ContestParticipation, Long>, JpaSpecificationExecutor<ContestParticipation> {
}
