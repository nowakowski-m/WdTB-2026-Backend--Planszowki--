package pl.wsb.planszowki.game.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.planszowki.game.entity.BoardGames;

import java.util.List;

/**
 * Repozytorium gier planszowych.
 */
public interface BoardGamesRepository extends JpaRepository<BoardGames, Long> {

    // P1: gry wydawców z podanego kraju (przez relację publisher), od najnowszego roku wydania
    List<BoardGames> findByPublisher_CountryOrderByReleaseYearDesc(String country);
}
