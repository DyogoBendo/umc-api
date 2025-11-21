package br.unioeste.umc.core.contestproblem.domain.entity;

import br.unioeste.umc.core.contest.domain.entity.Contest;
import br.unioeste.umc.core.problem.domain.entity.Problem;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter @Setter
public class ContestProblem {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne
    private Contest contest;

    @ManyToOne
    private Problem problem;

    private int position;
}
