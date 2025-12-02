package br.unioeste.umc.core.contestparticipation.domain.entity;

import br.unioeste.umc.core.competitor.domain.entity.Competitor;
import br.unioeste.umc.core.contest.domain.entity.Contest;
import br.unioeste.umc.core.entrytype.domain.entity.EntryType;
import br.unioeste.umc.core.platform.domain.entity.Platform;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Entity
@AllArgsConstructor @NoArgsConstructor
@Getter @Setter
public class ContestParticipation {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne
    private Contest contest;

    @ManyToMany
    private List<Competitor> team;

    @ManyToOne
    private Platform platform;

    private LocalDate date;
    private String link;

    @ManyToOne
    private EntryType entryType;
    private String goodPoints;
    private String badPoints;
    private String improvementIdeas;
    private String comments;
}
