package br.unioeste.umc.problemattempt;

import br.unioeste.umc.platform.domain.entity.Platform;
import br.unioeste.umc.problem.domain.entity.Problem;
import br.unioeste.umc.competitor.domain.entity.Competitor;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class ProblemAttempt {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne
    private Problem problem;

    @ManyToOne
    private Competitor user;

    @ManyToOne
    private Platform platform;

    private LocalDate date;
    private String link;
    private Integer time;
    private Integer wa;
    private Boolean neededHelp;
}
