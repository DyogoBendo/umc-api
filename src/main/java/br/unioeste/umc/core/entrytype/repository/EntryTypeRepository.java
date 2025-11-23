package br.unioeste.umc.core.entrytype.repository;

import br.unioeste.umc.core.entrytype.domain.entity.EntryType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface EntryTypeRepository extends JpaRepository<EntryType, Long>, JpaSpecificationExecutor<EntryType> {
}
