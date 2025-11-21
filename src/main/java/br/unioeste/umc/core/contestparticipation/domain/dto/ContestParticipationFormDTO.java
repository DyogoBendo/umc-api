package br.unioeste.umc.core.contestparticipation.domain.dto;

import br.unioeste.umc.core.competitor.domain.entity.Competitor;
import br.unioeste.umc.core.contest.domain.entity.Contest;
import br.unioeste.umc.core.platform.domain.entity.Platform;
import br.unioeste.umc.core.problemattempt.domain.entity.ProblemAttempt;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
public class ContestParticipationFormDTO {
    private Contest contest;
    private List<Competitor> team;
    private LocalDate date;
    private List<ProblemAttempt> problemAttempts;
    private Platform platform;
    private String link;
}
