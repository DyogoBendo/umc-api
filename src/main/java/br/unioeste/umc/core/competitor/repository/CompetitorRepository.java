package br.unioeste.umc.core.competitor.repository;

import br.unioeste.umc.core.competitor.domain.entity.Competitor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

@Repository
public interface CompetitorRepository extends JpaRepository<Competitor, Integer> {
    UserDetails findByUsername(String username);
}
