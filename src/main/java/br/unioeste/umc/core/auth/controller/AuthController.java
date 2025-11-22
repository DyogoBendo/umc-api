package br.unioeste.umc.core.auth.controller;

import br.unioeste.umc.config.security.TokenService;
import br.unioeste.umc.core.auth.domain.dto.AuthenticationDTO;
import br.unioeste.umc.core.auth.domain.dto.LoginResponseDTO;
import br.unioeste.umc.core.auth.domain.dto.RegisterDTO;
import br.unioeste.umc.core.competitor.domain.entity.Competitor;
import br.unioeste.umc.core.competitor.repository.CompetitorRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@AllArgsConstructor
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final CompetitorRepository repository;
    private final TokenService tokenService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody AuthenticationDTO data){
        UsernamePasswordAuthenticationToken usernamePassword = new UsernamePasswordAuthenticationToken(data.getUsername(), data.getPassword());
        System.out.println(usernamePassword);
        Authentication auth = this.authenticationManager.authenticate(usernamePassword);
        String token = tokenService.generateToken((Competitor) auth.getPrincipal());
        return ResponseEntity.ok(new LoginResponseDTO(token));
    }

    @PostMapping("/register")
    public ResponseEntity<Void> register(@RequestBody RegisterDTO data){
        if(this.repository.findByUsername(data.getUsername()) != null) return ResponseEntity.badRequest().build();

        String encryptedPassword = new BCryptPasswordEncoder().encode(data.getPassword());
        Competitor competitor = new Competitor();
        competitor.setName(data.getName());
        competitor.setUsername(data.getUsername());
        competitor.setPassword(encryptedPassword);

        this.repository.save(competitor);

        return ResponseEntity.ok().build();
    }
}
