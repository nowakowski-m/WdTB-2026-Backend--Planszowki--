package pl.wsb.planszowki.game.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Kategoria gry (strategiczna, imprezowa, rodzinna…). Gra może mieć kilka kategorii,
 * a kategoria obejmuje wiele gier: relacja wiele-do-wielu opisana w {@link BoardGames#getCategories()}.
 */
@Entity
@Table(name = "game_categories")
public class GameCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, unique = true, length = 60)
    private String name;

    @Column(name = "description", length = 300)
    private String description;

    @Column(name = "color_hex", length = 7)
    private String colorHex;

    @Column(name = "display_order", nullable = false)
    private Integer displayOrder;

    protected GameCategory() {
    }

    public GameCategory(String name, String description, String colorHex, Integer displayOrder) {
        this.name = name;
        this.description = description;
        this.colorHex = colorHex;
        this.displayOrder = displayOrder;
    }

    public Long getId() { return id; }

    public String getName() { return name; }

    public String getDescription() { return description; }

    public String getColorHex() { return colorHex; }

    public Integer getDisplayOrder() { return displayOrder; }
}
