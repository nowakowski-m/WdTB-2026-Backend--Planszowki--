package pl.wsb.planszowki.rental.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import pl.wsb.planszowki.account.domain.UserAccount;
import pl.wsb.planszowki.game.entity.BoardGames;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Wypożyczenie gry: kto, którą grę, na jaki okres, za ile i czy już oddał.
 */
@Entity
@Table(name = "game_rentals")
public class GameRental {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // wiele wypożyczeń → jedno konto użytkownika (kto wypożycza)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_account_id", nullable = false)
    private UserAccount userAccount;

    // wiele wypożyczeń → jedna gra (co jest wypożyczone)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "board_game_id", nullable = false)
    private BoardGames boardGame;

    @Embedded
    private RentalPeriod period;

    @Column(name = "returned_at")
    private LocalDateTime returnedAt;

    @Column(name = "total_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalPrice;

    @Column(name = "deposit", precision = 10, scale = 2)
    private BigDecimal deposit;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private RentalStatus status;

    @Column(name = "notes", length = 500)
    private String notes;

    protected GameRental() {
    }

    public GameRental(UserAccount userAccount, BoardGames boardGame, RentalPeriod period, BigDecimal totalPrice,
                      BigDecimal deposit) {
        this.userAccount = userAccount;
        this.boardGame = boardGame;
        this.period = period;
        this.totalPrice = totalPrice;
        this.deposit = deposit;
        this.status = RentalStatus.ACTIVE;
    }

    /** Czas wypożyczenia minął, a gra nie została jeszcze oddana. */
    public boolean isOverdue() {
        return returnedAt == null && status == RentalStatus.ACTIVE
                && LocalDateTime.now().isAfter(period.getDueAt());
    }

    public Long getId() { return id; }

    public UserAccount getUserAccount() { return userAccount; }

    public BoardGames getBoardGame() { return boardGame; }

    public RentalPeriod getPeriod() { return period; }

    public LocalDateTime getReturnedAt() { return returnedAt; }

    public BigDecimal getTotalPrice() { return totalPrice; }

    public BigDecimal getDeposit() { return deposit; }

    public RentalStatus getStatus() { return status; }

    public String getNotes() { return notes; }
}
