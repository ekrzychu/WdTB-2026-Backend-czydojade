INSERT INTO vehicle (fleet_number, transport_mode, capacity, active, line_id)
VALUES ('8102', 'BUS', 150, true, (SELECT id FROM line WHERE number = '145'));
