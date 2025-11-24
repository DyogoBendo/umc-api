package br.unioeste.umc.core.problemattempt.service;

import br.unioeste.umc.common.specification.BaseSpecification;
import br.unioeste.umc.common.specification.SpecificationHelper;
import br.unioeste.umc.core.contestproblem.domain.entity.ContestProblem;
import br.unioeste.umc.core.problem.domain.entity.Problem;
import br.unioeste.umc.core.problemattempt.domain.dto.ProblemAttemptFilterDTO;
import br.unioeste.umc.core.problemattempt.domain.entity.ProblemAttempt;
import br.unioeste.umc.core.problemattempt.repository.ProblemAttemptRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProblemAttemptService {
    private final ProblemAttemptRepository problemAttemptRepository;

    public Specification<ProblemAttempt> getSpecification(ProblemAttemptFilterDTO filterDTO){
        Specification<ProblemAttempt> contestParticipationIdSpecification =
                new BaseSpecification<>(SpecificationHelper.generateEqualsCriteria("contestParticipation.id", filterDTO.getContestParticipationId()));
        Specification<ProblemAttempt> startDateSpecification =
                new BaseSpecification<>(SpecificationHelper.generateGreaterThanCriteria("date", filterDTO.getStartDate()));
        Specification<ProblemAttempt> endDateSpecification =
                new BaseSpecification<>(SpecificationHelper.generateLessThanCriteria("date", filterDTO.getEndDate()));
        Specification<ProblemAttempt> competitorIdSpecification =
                new BaseSpecification<>(SpecificationHelper.generateEqualsCriteria("competitor.id", filterDTO.getCompetitorId()));

        return contestParticipationIdSpecification.and(startDateSpecification).and(endDateSpecification).and(competitorIdSpecification);
    }

    public List<ProblemAttempt> list(Specification<ProblemAttempt> specification) {
        return problemAttemptRepository.findAll(specification);
    }

    public void save(ProblemAttempt problemAttempt) {
        problemAttemptRepository.save(problemAttempt);
    }
}
