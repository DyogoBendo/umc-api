package br.unioeste.umc.core.contestparticipation.domain.dto;

import br.unioeste.umc.core.competitor.domain.entity.Competitor;
import br.unioeste.umc.core.contest.domain.entity.Contest;
import br.unioeste.umc.core.entrytype.domain.entity.EntryType;
import br.unioeste.umc.core.platform.domain.entity.Platform;
import br.unioeste.umc.core.problemattempt.domain.entity.ProblemAttempt;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
@ToString
public class ContestParticipationFormDTO {
    private Contest contest;
    private List<Competitor> team;
    private LocalDate date;
    private List<ProblemAttempt> problemAttempts;
    private Platform platform;
    private String link;
    private EntryType entryType;
    private String goodPoints;
    private String badPoints;
    private String improvementIdeas;
    private String comments;
}
