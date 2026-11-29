package pl.wsb.planszowki.rental.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.planszowki.rental.entity.GameRental;
import pl.wsb.planszowki.rental.entity.RentalStatus;

import java.util.List;

/**
 * Repozytorium wypożyczeń. Zapytania pochodne przechodzą przez relacje encji {@link GameRental}.
 */
public interface GameRentalRepository extends JpaRepository<GameRental, Long> {

    // wypożyczenia użytkownika o podanym e-mailu (przez relację userAccount)
    List<GameRental> findByUserAccount_Email(String email);

    // wypożyczenia gry o podanej nazwie w danym statusie (przez relację boardGame)
    List<GameRental> findByBoardGame_NameAndStatus(String name, RentalStatus status);

    // P3: dla każdej gry liczba wypożyczeń i suma opłat, od największego przychodu
    @Query("""
            select g.name as gameName, count(r) as rentals, sum(r.totalPrice) as revenue
            from GameRental r join r.boardGame g
            group by g.name
            order by sum(r.totalPrice) desc
            """)
    List<GameRevenue> revenueByGame();
}
