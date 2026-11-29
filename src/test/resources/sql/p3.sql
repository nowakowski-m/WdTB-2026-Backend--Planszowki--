-- P3: drugie wypożyczenie Dixita (gra 2), żeby zestawienie miało grupę z więcej niż jednym wierszem
insert into game_rentals (user_account_id, board_game_id, rented_at, due_at, returned_at, total_price, deposit, status, notes) values
    (2, 2, dateadd('DAY', -20, current_timestamp), dateadd('DAY', -15, current_timestamp), dateadd('DAY', -15, current_timestamp), 30.00, 30.00, 'RETURNED', null);
