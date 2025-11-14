package br.unioeste.umc.core.problemset.service;

import br.unioeste.umc.common.specification.BaseSpecification;
import br.unioeste.umc.common.specification.SpecificationHelper;
import br.unioeste.umc.core.problemset.domain.dto.ProblemSetFilterDTO;
import br.unioeste.umc.core.problemset.domain.entity.ProblemSet;
import br.unioeste.umc.core.problemset.repository.ProblemSetRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProblemSetService {
    private final ProblemSetRepository repository;

    public List<ProblemSet> findAll() {
        return repository.findAll();
    }

    public void save(ProblemSet problemSet){
        repository.save(problemSet);
    }

    public ProblemSet findById(Long id){
        return repository.findById(id).orElse(null);
    }

    public Page<ProblemSet> list(Specification<ProblemSet> specification, Pageable pageable){
        return repository.findAll(specification, pageable);
    }

    public List<ProblemSet> list(Specification<ProblemSet> specification){
        return repository.findAll(specification);
    }

    public Specification<ProblemSet> getSpecification(ProblemSetFilterDTO filterDTO){
        Specification<ProblemSet> nameSpecification =
                new BaseSpecification<>(SpecificationHelper.generateInnerLikeCriteria("name", filterDTO.getName()));
        return nameSpecification;
    }
}
