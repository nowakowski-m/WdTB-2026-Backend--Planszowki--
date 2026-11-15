package pl.wsb.planszowki.rental.repository;

import org.springframework.data.jpa.repository.JpaRepository;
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
}
