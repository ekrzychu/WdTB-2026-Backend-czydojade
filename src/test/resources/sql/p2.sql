INSERT INTO line_stop (line_id, stop_id, direction, stop_order)
VALUES (
    (SELECT id FROM line WHERE number = '10'),
    (SELECT id FROM stop WHERE code = 'ST001'),
    'Klecina',
    1
);
