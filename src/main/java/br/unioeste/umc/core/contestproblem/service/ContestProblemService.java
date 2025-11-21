package br.unioeste.umc.core.contestproblem.service;

import br.unioeste.umc.common.specification.BaseSpecification;
import br.unioeste.umc.common.specification.SpecificationHelper;
import br.unioeste.umc.core.contest.domain.entity.Contest;
import br.unioeste.umc.core.contestproblem.domain.dto.ContestProblemFilterDTO;
import br.unioeste.umc.core.contestproblem.domain.entity.ContestProblem;
import br.unioeste.umc.core.contestproblem.repository.ContestProblemRepository;
import br.unioeste.umc.core.problem.domain.dto.ProblemFilterDTO;
import br.unioeste.umc.core.problem.domain.entity.Problem;
import lombok.AllArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ContestProblemService {
    private final ContestProblemRepository contestProblemRepository;

    public List<ContestProblem> list(Specification<ContestProblem> specification){
        return contestProblemRepository.findAll(specification);
    }

    public Specification<ContestProblem> getSpecification(ContestProblemFilterDTO filterDTO){
        Specification<ContestProblem> contestIdSpecification =
                new BaseSpecification<>(SpecificationHelper.generateEqualsCriteria("contest.id", filterDTO.getContestId()));
        return contestIdSpecification;
    }

    public void saveAll(List<ContestProblem> contestProblems){
        contestProblemRepository.saveAll(contestProblems);
    }
}
