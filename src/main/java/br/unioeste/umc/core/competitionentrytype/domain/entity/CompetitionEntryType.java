package br.unioeste.umc.core.competitionentrytype.domain.entity;

import br.unioeste.umc.core.competition.domain.entity.Competition;
import br.unioeste.umc.core.entrytype.domain.entity.EntryType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@AllArgsConstructor @NoArgsConstructor
@Getter @Setter @ToString
public class CompetitionEntryType {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private Double difficultyA;
    private Double difficultyB;

    private Double timeA;
    private Double timeB;

    @ManyToOne
    private Competition competition;

    @ManyToOne
    private EntryType entryType;
}
