package pl.wsb.planszowki.inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.planszowki.inventory.entity.GameAvailability;

import java.util.Optional;

/**
 * Repozytorium dostępności gier w magazynie.
 */
public interface GameAvailabilityRepository extends JpaRepository<GameAvailability, Long> {

    // dostępność konkretnej gry (jedna gra ma jeden wiersz)
    Optional<GameAvailability> findByBoardGame_Id(Long boardGameId);
}
