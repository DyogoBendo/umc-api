package br.unioeste.umc.core.contest.service;

import br.unioeste.umc.common.specification.BaseSpecification;
import br.unioeste.umc.common.specification.SpecificationHelper;
import br.unioeste.umc.core.contest.domain.dto.ContestFilterDTO;
import br.unioeste.umc.core.contest.domain.entity.Contest;
import br.unioeste.umc.core.contest.repository.ContestRepository;
import br.unioeste.umc.core.problemattempt.domain.dto.ProblemAttemptFilterDTO;
import br.unioeste.umc.core.problemattempt.domain.entity.ProblemAttempt;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ContestService {
    private final ContestRepository contestRepository;

    public Contest findByIdOrNull(Long id){
        return contestRepository.findById(id).orElse(null);
    }

    public void save(Contest contest){
        contestRepository.save(contest);
    }

    public List<Contest> findAll(){
        return contestRepository.findAll();
    }

    public Specification<Contest> getSpecification(ContestFilterDTO filterDTO){
        Specification<Contest> titleSpecification =
                new BaseSpecification<>(SpecificationHelper.generateEqualsCriteria("title", filterDTO.getTitle()));

        return titleSpecification;
    }

    public List<Contest> list(Specification<Contest> specification) {
        return contestRepository.findAll(specification);
    }
}
