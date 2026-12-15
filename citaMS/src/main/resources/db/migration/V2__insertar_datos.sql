INSERT INTO cita (paciente_id, nutricionista_id, fecha, hora, motivo, estado) VALUES
    (2, 1, CURRENT_DATE + INTERVAL '3' DAY, '10:00', 'Primera consulta para bajar de peso', 'CONFIRMADA'),
    (2, 1, CURRENT_DATE + INTERVAL '17' DAY, '10:30', 'Control quincenal', 'PENDIENTE');
