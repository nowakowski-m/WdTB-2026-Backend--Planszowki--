package pl.wsb.planszowki.rental.dto;

import pl.wsb.planszowki.rental.repository.GameRevenue;

import java.math.BigDecimal;

/**
 * Wiersz raportu: przychód z jednej gry (pytanie P3).
 */
public class GameRevenueDTO {

    private final String gameName;
    private final long rentals;
    private final BigDecimal revenue;

    public GameRevenueDTO(String gameName, long rentals, BigDecimal revenue) {
        this.gameName = gameName;
        this.rentals = rentals;
        this.revenue = revenue;
    }

    public static GameRevenueDTO from(GameRevenue r) {
        return new GameRevenueDTO(r.getGameName(), r.getRentals(), r.getRevenue());
    }

    public String getGameName() { return gameName; }

    public long getRentals() { return rentals; }

    public BigDecimal getRevenue() { return revenue; }
}
