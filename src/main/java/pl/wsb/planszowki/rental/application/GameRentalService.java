package pl.wsb.planszowki.rental.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.planszowki.account.domain.UserAccount;
import pl.wsb.planszowki.account.repository.UserAccountRepository;
import pl.wsb.planszowki.game.entity.BoardGames;
import pl.wsb.planszowki.game.repository.BoardGamesRepository;
import pl.wsb.planszowki.inventory.entity.GameAvailability;
import pl.wsb.planszowki.inventory.repository.GameAvailabilityRepository;
import pl.wsb.planszowki.rental.dto.GameRentalSummaryDTO;
import pl.wsb.planszowki.rental.dto.NewGameRentalRequestDTO;
import pl.wsb.planszowki.rental.entity.GameRental;
import pl.wsb.planszowki.rental.entity.RentalPeriod;
import pl.wsb.planszowki.rental.repository.GameRentalRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Lista wypożyczeń i dodawanie nowego.
 */
@Service
@Transactional(readOnly = true)
public class GameRentalService {

    private final GameRentalRepository rentals;
    private final UserAccountRepository users;
    private final BoardGamesRepository games;
    private final GameAvailabilityRepository availability;

    public GameRentalService(GameRentalRepository rentals, UserAccountRepository users,
                             BoardGamesRepository games, GameAvailabilityRepository availability) {
        this.rentals = rentals;
        this.users = users;
        this.games = games;
        this.availability = availability;
    }

    public List<GameRentalSummaryDTO> all() {
        return rentals.findAll().stream().map(GameRentalSummaryDTO::from).toList();
    }

    @Transactional
    public GameRentalSummaryDTO add(NewGameRentalRequestDTO request) {
        UserAccount user = users.findById(request.getUserAccountId())
                .orElseThrow(() -> new CustomerNotFoundException(request.getUserAccountId()));
        BoardGames game = games.findById(request.getBoardGameId())
                .orElseThrow(() -> new BoardGameNotFoundException(request.getBoardGameId()));

        // nie wypożyczymy gry, której nie ma na półce
        GameAvailability stock = availability.findByBoardGame_Id(game.getId())
                .orElseThrow(() -> new GameNotAvailableException(game.getName()));
        if (stock.getQuantityAvailable() < 1) {
            throw new GameNotAvailableException(game.getName());
        }

        LocalDateTime now = LocalDateTime.now();
        BigDecimal price = game.getRentalPricePerDay().multiply(BigDecimal.valueOf(request.getDays()));
        GameRental saved = rentals.save(new GameRental(user, game,
                new RentalPeriod(now, now.plusDays(request.getDays())), price, request.getDeposit()));
        stock.takeOne();
        return GameRentalSummaryDTO.from(saved);
    }
}
