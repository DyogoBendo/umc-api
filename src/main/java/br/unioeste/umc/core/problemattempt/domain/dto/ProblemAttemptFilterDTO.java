package br.unioeste.umc.core.problemattempt.domain.dto;

import lombok.*;

import java.time.LocalDate;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
@ToString
public class ProblemAttemptFilterDTO {
    private Integer contestParticipationId;
    private LocalDate startDate;
    private LocalDate endDate;
    private Long competitorId;
}
