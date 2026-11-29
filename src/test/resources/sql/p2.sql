-- P2: drugie aktywne wypożyczenie Michała (konto 1), żeby sprawdzić, że klient pojawia się w wyniku tylko raz
insert into game_rentals (user_account_id, board_game_id, rented_at, due_at, returned_at, total_price, deposit, status, notes) values
    (1, 2, dateadd('DAY', -1, current_timestamp), dateadd('DAY', 6, current_timestamp), null, 42.00, 30.00, 'ACTIVE', null);
