package pl.wsb.planszowki.inventory.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import pl.wsb.planszowki.game.entity.BoardGames;

import java.time.LocalDateTime;

/**
 * Dostępność gry: ile sztuk danej gry mamy łącznie i ile jest teraz do wypożyczenia.
 * Każda gra ma dokładnie jeden wiersz dostępności (relacja jeden-do-jednego).
 */
@Entity
@Table(name = "game_availability")
public class GameAvailability {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // jedna gra ↔ jeden wiersz dostępności (kolumna unikalna)
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "board_game_id", nullable = false, unique = true)
    private BoardGames boardGame;

    @Column(name = "quantity_total", nullable = false)
    private Integer quantityTotal;

    @Column(name = "quantity_available", nullable = false)
    private Integer quantityAvailable;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    protected GameAvailability() {
    }

    public GameAvailability(BoardGames boardGame, Integer quantityTotal, Integer quantityAvailable) {
        this.boardGame = boardGame;
        this.quantityTotal = quantityTotal;
        this.quantityAvailable = quantityAvailable;
        this.updatedAt = LocalDateTime.now();
    }

    // jeden egzemplarz mniej do wypożyczenia
    public void takeOne() {
        this.quantityAvailable = quantityAvailable - 1;
        this.updatedAt = LocalDateTime.now();
    }

    public Long getId() { return id; }

    public BoardGames getBoardGame() { return boardGame; }

    public Integer getQuantityTotal() { return quantityTotal; }

    public Integer getQuantityAvailable() { return quantityAvailable; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
}
