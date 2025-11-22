package br.unioeste.umc.core.contest.domain.dto;

import br.unioeste.umc.core.contestproblem.domain.dto.ContestProblemDTO;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@AllArgsConstructor @Getter @Setter @NoArgsConstructor
public class ContestWithProblemsDTO {
    private Long id;
    private String title;
    private List<ContestProblemDTO> problems;
}
