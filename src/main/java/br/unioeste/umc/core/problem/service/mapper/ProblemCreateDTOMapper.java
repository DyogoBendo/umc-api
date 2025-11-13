package br.unioeste.umc.core.problem.service.mapper;

import br.unioeste.umc.core.problem.domain.dto.ProblemCreateDTO;
import br.unioeste.umc.core.problem.domain.entity.Problem;
import br.unioeste.umc.core.problemset.domain.entity.ProblemSet;

public class ProblemCreateDTOMapper {
    public static Problem convert(ProblemCreateDTO problemCreateDTO, ProblemSet problemSet){
        Problem problem = new Problem();
        problem.setTitle(problemCreateDTO.getTitle());
        problem.setProblemSet(problemSet);
        return problem;
    }
}
