INSERT INTO vehicle (fleet_number, transport_mode, capacity, active, line_id)
VALUES ('2200', 'TRAM', 200, true, (SELECT id FROM line WHERE number = '7'));
