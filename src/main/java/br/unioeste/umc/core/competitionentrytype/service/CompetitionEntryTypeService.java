package br.unioeste.umc.core.competitionentrytype.service;

import br.unioeste.umc.core.competition.domain.entity.Competition;
import br.unioeste.umc.core.competitionentrytype.domain.entity.CompetitionEntryType;
import br.unioeste.umc.core.competitionentrytype.repository.CompetitionEntryTypeRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CompetitionEntryTypeService {
    private final CompetitionEntryTypeRepository competitionEntryTypeRepository;

    public void save(CompetitionEntryType competitionEntryType){
        competitionEntryTypeRepository.save(competitionEntryType);
    }

    public List<CompetitionEntryType> findByCompetition(Competition competition) {
        return competitionEntryTypeRepository.findByCompetition(competition);
    }
}
