# Schemat bazy danych

Plik generują reguły projektu (panel Maven → Lifecycle → verify). Nie edytujcie go ręcznie.

Tabele: 7 (w tym tabele łączące @ManyToMany: board_game_categories) · kolumny: 41 · relacje: 3 × @ManyToOne, 1 × @OneToMany, 1 × @OneToOne, 1 × @ManyToMany

| Tabela | Encja | Kolumny | Klucze obce |
|---|---|---|---|
| board_games | BoardGames | 11 | publisher_id |
| game_availability | GameAvailability | 5 | board_game_id |
| game_categories | GameCategory | 5 | — |
| game_rentals | GameRental | 10 | board_game_id, user_account_id |
| publishers | Publisher | 5 | — |
| user_account | UserAccount | 5 | — |

```mermaid
erDiagram
    board_games {
        Long id PK
        String description
        Integer max_players
        Integer min_age
        Integer min_players
        String name
        Integer play_time_minutes
        BigDecimal price
        Long publisher_id FK
        Integer release_year
        BigDecimal rental_price_per_day
    }
    game_availability {
        Long id PK
        Long board_game_id FK
        Integer quantity_available
        Integer quantity_total
        LocalDateTime updated_at
    }
    game_categories {
        Long id PK
        String color_hex
        String description
        Integer display_order
        String name
    }
    game_rentals {
        Long id PK
        Long board_game_id FK
        BigDecimal deposit
        LocalDateTime due_at
        String notes
        LocalDateTime rented_at
        LocalDateTime returned_at
        RentalStatus status
        BigDecimal total_price
        Long user_account_id FK
    }
    publishers {
        Long id PK
        Boolean active
        String country
        String name
        String website
    }
    user_account {
        Long id PK
        LocalDateTime created_at
        String display_name
        String email
        AccountRole role
    }
    board_games ||--o{ game_rentals : "board_game_id"
    board_games ||--o| game_availability : "board_game_id"
    board_games }o--o{ game_categories : "board_game_categories"
    publishers ||--o{ board_games : "publisher_id"
    user_account ||--o{ game_rentals : "user_account_id"
```
