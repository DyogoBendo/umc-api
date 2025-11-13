package br.unioeste.umc.core.problemattempt.domain.entity;

import br.unioeste.umc.core.platform.domain.entity.Platform;
import br.unioeste.umc.core.problem.domain.entity.Problem;
import br.unioeste.umc.core.competitor.domain.entity.Competitor;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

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
}
