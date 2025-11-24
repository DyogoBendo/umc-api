package br.unioeste.umc.core.competition.mapper;

import br.unioeste.umc.core.competition.domain.dto.CompetitionFormDTO;
import br.unioeste.umc.core.competition.domain.entity.Competition;

public class CompetitionFormDTOMapper {
    public static Competition convert(CompetitionFormDTO formDTO){
        Competition competition = new Competition();
        competition.setName(formDTO.getName());
        competition.setStartDate(formDTO.getStartDate());
        competition.setEndDate(formDTO.getEndDate());
        return competition;
    }
}
