package br.unioeste.umc.core.platform.controller;

import br.unioeste.umc.common.specification.SpecificationHelper;
import br.unioeste.umc.core.platform.domain.dto.PlatformFilterDTO;
import br.unioeste.umc.core.platform.domain.entity.Platform;
import br.unioeste.umc.core.platform.service.PlatformService;
import br.unioeste.umc.common.utils.HttpUtils;
import lombok.AllArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping("/platform")
@AllArgsConstructor
public class PlatformController {
    private final PlatformService platformService;

    @GetMapping
    public ResponseEntity<List<Platform>> list(PlatformFilterDTO filter){
        Specification<Platform> specification = platformService.getSpecification(filter);
        return ResponseEntity.ok(platformService.list(specification));
    }

    @PostMapping
    public ResponseEntity<Platform> create(UriComponentsBuilder uriComponentsBuilder, @RequestBody Platform platform){
        platformService.save(platform);
        return ResponseEntity.created(HttpUtils.getCreatedPath(uriComponentsBuilder)).body(platform);
    }
}
