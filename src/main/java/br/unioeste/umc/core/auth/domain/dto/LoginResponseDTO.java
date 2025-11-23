package br.unioeste.umc.core.auth.domain.dto;

import br.unioeste.umc.core.competitor.domain.entity.Competitor;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
public class LoginResponseDTO {
    private String token;
    private Competitor competitor;
}
