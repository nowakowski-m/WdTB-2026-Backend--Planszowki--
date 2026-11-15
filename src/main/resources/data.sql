-- Dane startowe aplikacji. Tabele tworzy Hibernate z encji, a ten plik Spring Boot uruchamia zaraz potem.
-- LAB 01: dopiszcie tu konta wszystkich osób z zespołu (reguła R1.03).
-- LAB 02: dopiszcie dane do swoich tabel (kolejność: najpierw tabele, na które wskazują klucze obce).
insert into user_account (email, display_name, role, created_at) values
    ('s988234@student.wroclaw.merito.pl',   'Michal',   'USER',    current_timestamp),
    ('s762608@student.wroclaw.merito.pl',  'Kacper',  'USER',    current_timestamp),
    ('s205640@student.wroclaw.merito.pl',  'Oskar',  'USER',    current_timestamp),
    ('firma@example.com',       'Firma', 'PARTNER', current_timestamp),
    ('admin@example.com',       'Admin', 'ADMIN',   current_timestamp);

-- LAB 01: Wasze konta (zmieńcie na swoje dane, rola USER)
-- insert into user_account (email, display_name, role, created_at) values
--     ('imie.nazwisko@student.merito.pl', 'Imię', 'USER', current_timestamp);

-- ===== LAB 03 · publishers =====
insert into publishers (name, country, website, active) values
    ('Galakta', 'Polska', 'https://galakta.pl',   true),
    ('Rebel',   'Polska', 'https://www.rebel.pl', true),
    ('Bard',    'Polska', null,                   true);

-- ===== LAB 03 · game_categories =====
insert into game_categories (name, description, color_hex, display_order) values
    ('Strategiczna', 'Planowanie, zarządzanie zasobami, dłuższe partie.', '#1F6FEB', 1),
    ('Imprezowa',    'Szybkie zasady, dużo graczy, dobra na spotkania.',  '#D29922', 2),
    ('Rodzinna',     'Proste zasady, dla dzieci i dorosłych.',            '#2DA44E', 3);

-- ===== LAB 02 · board_games =====
-- publisher_id: numer wiersza z sekcji publishers (1 = Galakta, 2 = Rebel, 3 = Bard)
insert into board_games (name, publisher_id, price, rental_price_per_day, min_players, max_players, play_time_minutes, min_age, release_year, description) values
    ('Catan',       1, 169.00, 8.00, 3, 4, 90, 10, 1995, 'Handel i budowa osad na wyspie Catan.'),
    ('Dixit',       2, 139.00, 6.00, 3, 8, 30, 8,  2008, 'Skojarzenia budowane na ilustracjach.'),
    ('Carcassonne', 3,  99.00, 5.00, 2, 5, 45, 7,  2000, 'Układanie kafelków i zdobywanie punktów.');

-- ===== LAB 03 · board_game_categories =====
-- pary (gra, kategoria): board_game_id z sekcji board_games, category_id z sekcji game_categories
insert into board_game_categories (board_game_id, category_id) values
    (1, 1),                     -- Catan: strategiczna
    (1, 3),                     -- Catan: rodzinna
    (2, 2),                     -- Dixit: imprezowa
    (2, 3),                     -- Dixit: rodzinna
    (3, 3);                     -- Carcassonne: rodzinna

-- ===== LAB 02 · game_availability =====
-- board_game_id: jedna gra ma jeden wiersz dostępności (relacja jeden-do-jednego, numery się nie powtarzają)
insert into game_availability (board_game_id, quantity_total, quantity_available, updated_at) values
    (1, 3, 2, current_timestamp),
    (2, 2, 2, current_timestamp),
    (3, 4, 3, current_timestamp);

-- ===== LAB 02 · game_rentals =====
-- user_account_id: numer konta z sekcji user_account (1 = Michal, 2 = Kacper, 3 = Oskar); board_game_id: numer gry
insert into game_rentals (user_account_id, board_game_id, rented_at, due_at, returned_at, total_price, deposit, status, notes) values
    (1, 1, dateadd('DAY', -10, current_timestamp), dateadd('DAY', -3, current_timestamp), null, 56.00, 50.00, 'ACTIVE', 'Po terminie'),
    (2, 3, dateadd('DAY', -2, current_timestamp),  dateadd('DAY', 5, current_timestamp),  null, 35.00, 30.00, 'ACTIVE', null),
    (3, 2, dateadd('DAY', -14, current_timestamp), dateadd('DAY', -7, current_timestamp), dateadd('DAY', -7, current_timestamp), 42.00, 30.00, 'RETURNED', null);
