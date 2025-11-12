package br.unioeste.umc.platform.service;

import br.unioeste.umc.platform.domain.entity.Platform;
import br.unioeste.umc.platform.repository.PlatformRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class PlatformService {
    private final PlatformRepository repository;

    public List<Platform> list(){
        return repository.findAll();
    }

    public void save(Platform platform) {
        repository.save(platform);
    }
}
