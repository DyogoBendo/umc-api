package br.unioeste.umc.core.problem.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @AllArgsConstructor
@NoArgsConstructor @Setter
public class ProblemFilterDTO {
    private String title;
    private String problemSetName;
    private Long problemSetId;
}
