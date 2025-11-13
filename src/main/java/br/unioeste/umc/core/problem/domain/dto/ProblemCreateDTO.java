package br.unioeste.umc.core.problem.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
public class ProblemCreateDTO {
    private String title;
    private Long problemSetId;
}
