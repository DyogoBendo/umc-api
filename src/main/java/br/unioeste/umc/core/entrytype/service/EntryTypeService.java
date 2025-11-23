package br.unioeste.umc.core.entrytype.service;

import br.unioeste.umc.common.specification.BaseSpecification;
import br.unioeste.umc.common.specification.SpecificationHelper;
import br.unioeste.umc.core.entrytype.domain.dto.EntryFilterDTO;
import br.unioeste.umc.core.entrytype.domain.entity.EntryType;
import br.unioeste.umc.core.entrytype.repository.EntryTypeRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class EntryTypeService {
    private final EntryTypeRepository entryTypeRepository;

    public Specification<EntryType> getSpecification(EntryFilterDTO filterDTO){
        return new BaseSpecification<>(SpecificationHelper.generateEqualsCriteria("isFromContest", filterDTO.getFromContest()));
    }

    public List<EntryType> list(Specification<EntryType> specification){
        return entryTypeRepository.findAll(specification);
    }

    public void save(EntryType entryType) {
        entryTypeRepository.save(entryType);
    }
}
