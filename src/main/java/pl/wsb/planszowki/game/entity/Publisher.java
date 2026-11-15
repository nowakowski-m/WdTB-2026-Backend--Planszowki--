package pl.wsb.planszowki.game.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

/**
 * Wydawca gier planszowych. Jeden wydawca wydaje wiele gier z katalogu.
 */
@Entity
@Table(name = "publishers")
public class Publisher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, unique = true, length = 80)
    private String name;

    @Column(name = "country", nullable = false, length = 60)
    private String country;

    @Column(name = "website", length = 200)
    private String website;

    @Column(name = "active", nullable = false)
    private Boolean active;

    // druga strona relacji BoardGames.publisher: lista gier tego wydawcy (bez nowej kolumny)
    @OneToMany(mappedBy = "publisher")
    private List<BoardGames> games = new ArrayList<>();

    protected Publisher() {
    }

    public Publisher(String name, String country, String website) {
        this.name = name;
        this.country = country;
        this.website = website;
        this.active = true;
    }

    public Long getId() { return id; }

    public String getName() { return name; }

    public String getCountry() { return country; }

    public String getWebsite() { return website; }

    public Boolean getActive() { return active; }

    public List<BoardGames> getGames() { return games; }
}
