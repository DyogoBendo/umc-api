package br.unioeste.umc.core.entrytype.controller;

import br.unioeste.umc.core.entrytype.domain.dto.EntryFilterDTO;
import br.unioeste.umc.core.entrytype.domain.entity.EntryType;
import br.unioeste.umc.core.entrytype.service.EntryTypeService;
import lombok.AllArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/entry-type")
@AllArgsConstructor
public class EntryTypeController {
    private final EntryTypeService entryTypeService;

    @PostMapping
    public ResponseEntity<EntryType> create(@RequestBody EntryType entryType){
        entryTypeService.save(entryType);
        return ResponseEntity.ok(entryType);
    }

    @GetMapping
    public ResponseEntity<List<EntryType>> list(EntryFilterDTO filterDTO){
        Specification<EntryType> specification = entryTypeService.getSpecification(filterDTO);
        return ResponseEntity.ok(entryTypeService.list(specification));
    }
}

