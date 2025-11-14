package br.unioeste.umc.core.platform.service;

import br.unioeste.umc.common.specification.BaseSpecification;
import br.unioeste.umc.common.specification.SpecificationHelper;
import br.unioeste.umc.core.platform.domain.dto.PlatformFilterDTO;
import br.unioeste.umc.core.platform.domain.entity.Platform;
import br.unioeste.umc.core.platform.repository.PlatformRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class PlatformService {
    private final PlatformRepository repository;

    public List<Platform> list(Specification<Platform> specification) {
        return repository.findAll(specification);
    }

    public Specification<Platform> getSpecification(PlatformFilterDTO filter) {
        Specification<Platform> nameSpecification =
                new BaseSpecification<>(SpecificationHelper.generateInnerLikeCriteria("name", filter.getName()));

        return nameSpecification;
    }

    public void save(Platform platform) {
        repository.save(platform);
    }
}
