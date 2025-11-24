package br.unioeste.umc.core.competition.domain.dto;

import br.unioeste.umc.core.competitor.domain.entity.Competitor;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
public class CompetitorRankDTO {
    private Long score;
    private Integer solvedProblems;
    private Competitor competitor;
}
