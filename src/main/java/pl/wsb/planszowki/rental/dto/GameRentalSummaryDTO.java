package pl.wsb.planszowki.rental.dto;

import pl.wsb.planszowki.rental.entity.GameRental;
import pl.wsb.planszowki.rental.entity.RentalStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Wypożyczenie na liście: to, co klient API widzi o jednym wypożyczeniu.
 */
public class GameRentalSummaryDTO {

    private final Long id;
    private final String customer;
    private final String game;
    private final LocalDateTime rentedAt;
    private final LocalDateTime dueAt;
    private final BigDecimal totalPrice;
    private final RentalStatus status;

    public GameRentalSummaryDTO(Long id, String customer, String game, LocalDateTime rentedAt,
                                LocalDateTime dueAt, BigDecimal totalPrice, RentalStatus status) {
        this.id = id;
        this.customer = customer;
        this.game = game;
        this.rentedAt = rentedAt;
        this.dueAt = dueAt;
        this.totalPrice = totalPrice;
        this.status = status;
    }

    public static GameRentalSummaryDTO from(GameRental r) {
        return new GameRentalSummaryDTO(r.getId(), r.getUserAccount().getDisplayName(),
                r.getBoardGame().getName(), r.getPeriod().getRentedAt(), r.getPeriod().getDueAt(),
                r.getTotalPrice(), r.getStatus());
    }

    public Long getId() { return id; }

    public String getCustomer() { return customer; }

    public String getGame() { return game; }

    public LocalDateTime getRentedAt() { return rentedAt; }

    public LocalDateTime getDueAt() { return dueAt; }

    public BigDecimal getTotalPrice() { return totalPrice; }

    public RentalStatus getStatus() { return status; }
}
