package pl.wsb.planszowki.rental.repository;

import java.math.BigDecimal;

/**
 * Projekcja P3: wiersz zestawienia „przychód z gry”. Aliasy w zapytaniu = nazwy getterów.
 */
public interface GameRevenue {

    String getGameName();

    long getRentals();

    BigDecimal getRevenue();
}
