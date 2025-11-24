package br.unioeste.umc.core.competitionentrytype.repository;

import br.unioeste.umc.core.competition.domain.entity.Competition;
import br.unioeste.umc.core.competitionentrytype.domain.entity.CompetitionEntryType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CompetitionEntryTypeRepository extends JpaRepository<CompetitionEntryType, Long>, JpaSpecificationExecutor<CompetitionEntryType> {
    List<CompetitionEntryType> findByCompetition(Competition competition);
}
