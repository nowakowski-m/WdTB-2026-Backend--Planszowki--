package pl.wsb.planszowki.rental.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.planszowki.rental.dto.GameRentalDetailsDTO;
import pl.wsb.planszowki.rental.dto.GameRevenueDTO;
import pl.wsb.planszowki.rental.repository.GameRentalRepository;

import java.util.List;

/**
 * Szczegóły jednego wypożyczenia i raport przychodów z gier.
 */
@Service
@Transactional(readOnly = true)
public class RentalDetailsService {

    private final GameRentalRepository rentals;

    public RentalDetailsService(GameRentalRepository rentals) {
        this.rentals = rentals;
    }

    public GameRentalDetailsDTO byId(Long id) {
        return rentals.findById(id)
                .map(GameRentalDetailsDTO::from)
                .orElseThrow(() -> new GameRentalNotFoundException(id));
    }

    // P3: przychód z każdej gry
    public List<GameRevenueDTO> revenueByGame() {
        return rentals.revenueByGame().stream().map(GameRevenueDTO::from).toList();
    }
}
