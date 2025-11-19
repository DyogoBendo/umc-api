package br.unioeste.umc.core.problem.service;

import br.unioeste.umc.common.specification.BaseSpecification;
import br.unioeste.umc.common.specification.SpecificationHelper;
import br.unioeste.umc.core.problem.domain.dto.ProblemFilterDTO;
import br.unioeste.umc.core.problem.domain.entity.Problem;
import br.unioeste.umc.core.problem.repository.ProblemRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProblemService {
    private final ProblemRepository repository;

    public List<Problem> findAll() {
        return repository.findAll();
    }

    public List<Problem> list(Specification<Problem> specification) {
        return repository.findAll(specification);
    }

    public void save(Problem problem) {
        repository.save(problem);
    }

    public Specification<Problem> getSpecification(ProblemFilterDTO filterDTO){
        Specification<Problem> nameSpecification =
                new BaseSpecification<>(SpecificationHelper.generateInnerLikeCriteria("title", filterDTO.getTitle()));
        Specification<Problem> problemSetNameSpecification =
                new BaseSpecification<>(SpecificationHelper.generateInnerLikeCriteria("problemSet.name", filterDTO.getProblemSetName()));

        Specification<Problem> problemSetIdSpecification =
                new BaseSpecification<>(SpecificationHelper.generateEqualsCriteria("problemSet.id", filterDTO.getProblemSetId()));

        return nameSpecification.and(problemSetNameSpecification).and(problemSetIdSpecification);
    }
}
