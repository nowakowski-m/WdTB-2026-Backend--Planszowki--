package pl.wsb.planszowki.rental.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P3GameRentalRepositoryTest {

    @Autowired
    private GameRentalRepository rentals;

    @Test
    @Sql("/sql/p3.sql")
    @DisplayName("P3 Ile razy wypożyczono każdą grę i jaki przyniosła łączny przychód? Od największego przychodu")
    void p3RevenueByGame() {
        List<GameRevenue> rows = rentals.revenueByGame();

        // data.sql + p3.sql: Dixit 42 + 30 = 72 (2 razy), Catan 56 (1), Carcassonne 35 (1)
        assertThat(rows).extracting(GameRevenue::getGameName).containsExactly("Dixit", "Catan", "Carcassonne");
        assertThat(rows).extracting(GameRevenue::getRentals).containsExactly(2L, 1L, 1L);
        assertThat(rows.get(0).getRevenue()).isEqualByComparingTo(new BigDecimal("72.00"));
        assertThat(rows.get(2).getRevenue()).isEqualByComparingTo(new BigDecimal("35.00"));
    }
}
