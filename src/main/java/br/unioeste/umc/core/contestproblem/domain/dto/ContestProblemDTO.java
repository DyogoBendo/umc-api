package br.unioeste.umc.core.contestproblem.domain.dto;

import br.unioeste.umc.core.problem.domain.entity.Problem;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
public class ContestProblemDTO {
    private Problem problem;
    private int position;

}
