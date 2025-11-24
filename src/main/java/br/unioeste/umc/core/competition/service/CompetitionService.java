package br.unioeste.umc.core.competition.service;

import br.unioeste.umc.core.competition.domain.entity.Competition;
import br.unioeste.umc.core.competition.repository.CompetitionRepository;
import br.unioeste.umc.core.competitionentrytype.domain.entity.CompetitionEntryType;
import br.unioeste.umc.core.problemattempt.domain.entity.ProblemAttempt;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.antlr.v4.runtime.atn.LexerPopModeAction;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CompetitionService {
    private final CompetitionRepository competitionRepository;

    public void save(Competition competition) {
        competitionRepository.save(competition);
    }

    public List<Competition> list() {
        return competitionRepository.findAll();
    }

    public Competition findByIdOrNull(Long id) {
        return competitionRepository.findById(id).orElse(null);
    }

    public Double calculateScore(ProblemAttempt problemAttempt, CompetitionEntryType competitionEntryType){
        if(problemAttempt.getEntryType() != competitionEntryType.getEntryType()) return 0d;
        Double difficulty = Math.pow(Math.E, problemAttempt.getGeneralDifficulty()) * competitionEntryType.getDifficultyA() + competitionEntryType.getDifficultyB();

        double timeLog = Math.log(problemAttempt.getTime());
        if (timeLog < 0) timeLog = 0;
        Double time =  timeLog * competitionEntryType.getTimeA() + competitionEntryType.getTimeB();
        return difficulty + time;
    }
}
