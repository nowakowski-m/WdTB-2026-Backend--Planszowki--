package pl.wsb.planszowki.game.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.planszowki.game.entity.Publisher;

/**
 * Repozytorium wydawców gier.
 */
public interface PublisherRepository extends JpaRepository<Publisher, Long> {
}
