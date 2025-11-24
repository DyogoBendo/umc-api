package br.unioeste.umc.core.competition.domain.dto;

import br.unioeste.umc.core.competitionentrytype.domain.entity.CompetitionEntryType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
public class CompetitionDTO {
    private Long id;
    private String name;
    private LocalDate startDate;
    private LocalDate endDate;
    private List<CompetitorRankDTO> rank;
    private List<CompetitionEntryType> competitionEntryTypes;
}
