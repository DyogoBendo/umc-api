package br.unioeste.umc.core.contestparticipation.mapper;

import br.unioeste.umc.core.contestparticipation.domain.dto.ContestParticipationFormDTO;
import br.unioeste.umc.core.contestparticipation.domain.entity.ContestParticipation;

public class ContestParticipationFormDTOMapper {
    public static ContestParticipation convert(ContestParticipationFormDTO formDTO){
        ContestParticipation contestParticipation = new ContestParticipation();
        contestParticipation.setContest(formDTO.getContest());
        contestParticipation.setTeam(formDTO.getTeam());
        contestParticipation.setDate(formDTO.getDate());
        contestParticipation.setPlatform(formDTO.getPlatform());
        contestParticipation.setLink(formDTO.getLink());
        contestParticipation.setEntryType(formDTO.getEntryType());
        contestParticipation.setComments(formDTO.getComments());
        contestParticipation.setBadPoints(formDTO.getBadPoints());
        contestParticipation.setGoodPoints(formDTO.getGoodPoints());
        contestParticipation.setImprovementIdeas(formDTO.getImprovementIdeas());
        return contestParticipation;
    }
}
