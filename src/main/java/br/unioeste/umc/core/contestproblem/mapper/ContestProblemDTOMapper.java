package br.unioeste.umc.core.contestproblem.mapper;

import br.unioeste.umc.core.contestproblem.domain.dto.ContestProblemDTO;
import br.unioeste.umc.core.contestproblem.domain.entity.ContestProblem;

import java.util.List;

public class ContestProblemDTOMapper {
    public static ContestProblemDTO convert(ContestProblem contestProblem){
        return new ContestProblemDTO(
                contestProblem.getProblem(),
                contestProblem.getPosition()
        );
    }

    public static List<ContestProblemDTO> convert(List<ContestProblem> contestProblems){
        return contestProblems.stream().map(ContestProblemDTOMapper::convert).toList();
    }
}
