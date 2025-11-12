package br.unioeste.umc.platform.controller;

import br.unioeste.umc.platform.domain.entity.Platform;
import br.unioeste.umc.platform.service.PlatformService;
import br.unioeste.umc.utils.HttpUtils;
import lombok.AllArgsConstructor;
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
    public ResponseEntity<List<Platform>> list(){
        return ResponseEntity.ok(platformService.list());
    }

    @PostMapping
    public ResponseEntity<Platform> create(UriComponentsBuilder uriComponentsBuilder, @RequestBody Platform platform){
        platformService.save(platform);
        return ResponseEntity.created(HttpUtils.getCreatedPath(uriComponentsBuilder)).body(platform);
    }
}
