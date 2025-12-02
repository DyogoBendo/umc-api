package br.unioeste.umc.core.problemattempt.domain.entity;

import br.unioeste.umc.core.contestparticipation.domain.entity.ContestParticipation;
import br.unioeste.umc.core.entrytype.domain.entity.EntryType;
import br.unioeste.umc.core.platform.domain.entity.Platform;
import br.unioeste.umc.core.problem.domain.entity.Problem;
import br.unioeste.umc.core.competitor.domain.entity.Competitor;
import br.unioeste.umc.core.topic.domain.entity.Topic;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Entity
@Getter @Setter
public class ProblemAttempt {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne
    private Problem problem;

    @ManyToOne
    private Competitor competitor;

    @ManyToOne
    private Platform platform;

    private LocalDate date;
    private String link;
    private Integer time;
    private Integer wa;
    private Boolean neededHelp;
    private Boolean solved;
    private Integer theoryDifficulty;
    private Integer observationDifficulty;
    private Integer implementationDifficulty;
    private Integer generalDifficulty;
    private String tricks;
    private String generalIdea;
    private String comments;

    @ManyToMany
    private List<Topic> topics;

    @ManyToOne
    private ContestParticipation    contestParticipation;

    @ManyToOne
    private EntryType entryType;
}
