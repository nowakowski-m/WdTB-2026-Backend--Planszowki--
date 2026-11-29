package pl.wsb.planszowki.inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.planszowki.inventory.entity.GameAvailability;

/**
 * Repozytorium dostępności gier w magazynie.
 */
public interface GameAvailabilityRepository extends JpaRepository<GameAvailability, Long> {
}
