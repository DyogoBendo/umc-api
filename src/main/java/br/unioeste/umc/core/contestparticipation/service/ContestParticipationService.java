package br.unioeste.umc.core.contestparticipation.service;

import br.unioeste.umc.core.contestparticipation.domain.entity.ContestParticipation;
import br.unioeste.umc.core.contestparticipation.repository.ContestParticipationRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ContestParticipationService {
    private final ContestParticipationRepository contestParticipationRepository;

    public void save(ContestParticipation contestParticipation){
        contestParticipationRepository.save(contestParticipation);
    }
}
