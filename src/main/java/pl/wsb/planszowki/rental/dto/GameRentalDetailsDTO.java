package pl.wsb.planszowki.rental.dto;

import pl.wsb.planszowki.rental.entity.GameRental;
import pl.wsb.planszowki.rental.entity.RentalStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Pełne dane jednego wypożyczenia (GET po id).
 */
public class GameRentalDetailsDTO {

    private final Long id;
    private final String customerName;
    private final String customerEmail;
    private final String gameName;
    private final String publisher;
    private final LocalDateTime rentedAt;
    private final LocalDateTime dueAt;
    private final LocalDateTime returnedAt;
    private final BigDecimal totalPrice;
    private final BigDecimal deposit;
    private final RentalStatus status;
    private final String notes;
    private final boolean overdue;

    public GameRentalDetailsDTO(Long id, String customerName, String customerEmail, String gameName,
                                String publisher, LocalDateTime rentedAt, LocalDateTime dueAt,
                                LocalDateTime returnedAt, BigDecimal totalPrice, BigDecimal deposit,
                                RentalStatus status, String notes, boolean overdue) {
        this.id = id;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.gameName = gameName;
        this.publisher = publisher;
        this.rentedAt = rentedAt;
        this.dueAt = dueAt;
        this.returnedAt = returnedAt;
        this.totalPrice = totalPrice;
        this.deposit = deposit;
        this.status = status;
        this.notes = notes;
        this.overdue = overdue;
    }

    public static GameRentalDetailsDTO from(GameRental r) {
        return new GameRentalDetailsDTO(r.getId(), r.getUserAccount().getDisplayName(),
                r.getUserAccount().getEmail(), r.getBoardGame().getName(),
                r.getBoardGame().getPublisher().getName(), r.getPeriod().getRentedAt(),
                r.getPeriod().getDueAt(), r.getReturnedAt(), r.getTotalPrice(), r.getDeposit(),
                r.getStatus(), r.getNotes(), r.isOverdue());
    }

    public Long getId() { return id; }

    public String getCustomerName() { return customerName; }

    public String getCustomerEmail() { return customerEmail; }

    public String getGameName() { return gameName; }

    public String getPublisher() { return publisher; }

    public LocalDateTime getRentedAt() { return rentedAt; }

    public LocalDateTime getDueAt() { return dueAt; }

    public LocalDateTime getReturnedAt() { return returnedAt; }

    public BigDecimal getTotalPrice() { return totalPrice; }

    public BigDecimal getDeposit() { return deposit; }

    public RentalStatus getStatus() { return status; }

    public String getNotes() { return notes; }

    public boolean isOverdue() { return overdue; }
}
