package pl.wsb.planszowki.rental.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

/**
 * Dane nowego wypożyczenia przysyłane przez klienta. Id nadaje baza, cenę liczy serwis.
 */
public class NewGameRentalRequestDTO {

    @NotNull
    private Long userAccountId;

    @NotNull
    private Long boardGameId;

    // na ile dni
    @NotNull
    @Min(1)
    @Max(30)
    private Integer days;

    @NotNull
    @PositiveOrZero
    private BigDecimal deposit;

    public NewGameRentalRequestDTO() {
    }

    public Long getUserAccountId() { return userAccountId; }

    public void setUserAccountId(Long userAccountId) { this.userAccountId = userAccountId; }

    public Long getBoardGameId() { return boardGameId; }

    public void setBoardGameId(Long boardGameId) { this.boardGameId = boardGameId; }

    public Integer getDays() { return days; }

    public void setDays(Integer days) { this.days = days; }

    public BigDecimal getDeposit() { return deposit; }

    public void setDeposit(BigDecimal deposit) { this.deposit = deposit; }
}
