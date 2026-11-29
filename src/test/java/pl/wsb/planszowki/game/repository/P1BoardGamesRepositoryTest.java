package pl.wsb.planszowki.game.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.planszowki.game.entity.BoardGames;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1BoardGamesRepositoryTest {

    @Autowired
    private BoardGamesRepository boardGames;

    @Test
    @DisplayName("P1 Jakie gry wydali wydawcy z podanego kraju? Od najnowszego roku wydania")
    void p1GamesOfPublishersFromCountry() {
        List<BoardGames> found = boardGames.findByPublisher_CountryOrderByReleaseYearDesc("Polska");

        // data.sql: Dixit (2008, Rebel), Carcassonne (2000, Bard), Catan (1995, Galakta)
        assertThat(found).extracting(BoardGames::getName).containsExactly("Dixit", "Carcassonne", "Catan");
    }

    @Test
    @DisplayName("P1 Brak gier dla kraju bez wydawców")
    void p1NoGamesForUnknownCountry() {
        assertThat(boardGames.findByPublisher_CountryOrderByReleaseYearDesc("Niemcy")).isEmpty();
    }
}
