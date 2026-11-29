package pl.wsb.planszowki.game.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.planszowki.game.entity.GameCategory;

/**
 * Repozytorium kategorii gier.
 */
public interface GameCategoryRepository extends JpaRepository<GameCategory, Long> {
}
