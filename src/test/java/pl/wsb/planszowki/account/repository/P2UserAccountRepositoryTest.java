package pl.wsb.planszowki.account.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.planszowki.account.domain.UserAccount;
import pl.wsb.planszowki.rental.entity.RentalStatus;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2UserAccountRepositoryTest {

    @Autowired
    private UserAccountRepository accounts;

    @Test
    @Sql("/sql/p2.sql")
    @DisplayName("P2 Którzy klienci mają co najmniej jedno wypożyczenie gry o podanym statusie? Każdy klient tylko raz")
    void p2CustomersWithActiveRental() {
        List<UserAccount> found = accounts.customersWithRentalStatus(RentalStatus.ACTIVE);

        // data.sql + p2.sql: Michal ma dwa aktywne wypożyczenia, Kacper jedno; Oskar tylko zwrócone
        assertThat(found).extracting(UserAccount::getDisplayName).containsExactly("Kacper", "Michal");
    }

    @Test
    @DisplayName("P2 Klienci ze zwróconym wypożyczeniem")
    void p2CustomersWithReturnedRental() {
        List<UserAccount> found = accounts.customersWithRentalStatus(RentalStatus.RETURNED);

        assertThat(found).extracting(UserAccount::getDisplayName).containsExactly("Oskar");
    }
}
