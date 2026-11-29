package pl.wsb.planszowki.account.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.planszowki.account.domain.UserAccount;
import pl.wsb.planszowki.rental.entity.RentalStatus;

import java.util.List;

/**
 * Repozytorium kont użytkowników.
 */
public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {

    // P2: klienci z co najmniej jednym wypożyczeniem o podanym statusie; distinct, żeby każdy klient był raz
    @Query("""
            select distinct u
            from GameRental r join r.userAccount u
            where r.status = :status
            order by u.displayName
            """)
    List<UserAccount> customersWithRentalStatus(@Param("status") RentalStatus status);
}
