package br.unioeste.umc.core.contest.mapper;

import br.unioeste.umc.core.contest.domain.dto.ContestWithProblemsDTO;
import br.unioeste.umc.core.contest.domain.entity.Contest;
import br.unioeste.umc.core.contestproblem.domain.dto.ContestProblemDTO;

import java.util.List;

public class ContestWithProblemsDTOMapper {
    public static ContestWithProblemsDTO convert(Contest contest, List<ContestProblemDTO> problems){
        return new ContestWithProblemsDTO(contest.getId(), contest.getTitle(), problems);
    }
}
