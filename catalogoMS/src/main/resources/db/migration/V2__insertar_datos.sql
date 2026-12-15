INSERT INTO tipo_servicio (nombre) VALUES
    ('Consulta'),
    ('Plan'),
    ('Evaluación'),
    ('Taller');

INSERT INTO servicio (codigo, nombre, duracion, modalidad, precio, descripcion, imagen, destacado, tipo_servicio_id) VALUES
    ('CN001', 'Primera consulta nutricional', '50 min', 'Presencial', 35000,
     'Evaluación inicial: anamnesis, antropometría completa y diseño del primer plan alimenticio.',
     '/img/servicio-consulta.png', 1, (SELECT id FROM tipo_servicio WHERE nombre = 'Consulta'));

INSERT INTO servicio (codigo, nombre, duracion, modalidad, precio, descripcion, imagen, destacado, tipo_servicio_id) VALUES
    ('CN002', 'Control nutricional', '30 min', 'Presencial', 25000,
     'Seguimiento mensual: medición de indicadores y ajuste del plan vigente.',
     '/img/servicio-consulta.png', 0, (SELECT id FROM tipo_servicio WHERE nombre = 'Consulta'));

INSERT INTO servicio (codigo, nombre, duracion, modalidad, precio, descripcion, imagen, destacado, tipo_servicio_id) VALUES
    ('CN003', 'Control nutricional quincenal', '30 min', 'Presencial', 22000,
     'Seguimiento intensivo cada 15 días. Recomendado en los primeros 2 meses.',
     '/img/servicio-consulta.png', 0, (SELECT id FROM tipo_servicio WHERE nombre = 'Consulta'));

INSERT INTO servicio (codigo, nombre, duracion, modalidad, precio, descripcion, imagen, destacado, tipo_servicio_id) VALUES
    ('CN004', 'Teleconsulta nutricional', '30 min', 'Online', 20000,
     'Consulta de seguimiento por videollamada. Requiere una consulta presencial previa.',
     '/img/servicio-consulta.png', 0, (SELECT id FROM tipo_servicio WHERE nombre = 'Consulta'));

INSERT INTO servicio (codigo, nombre, duracion, modalidad, precio, descripcion, imagen, destacado, tipo_servicio_id) VALUES
    ('CN005', 'Consulta de urgencia', '30 min', 'Presencial', 28000,
     'Para pacientes que necesitan atención fuera de su control habitual.',
     '/img/servicio-consulta.png', 0, (SELECT id FROM tipo_servicio WHERE nombre = 'Consulta'));

INSERT INTO servicio (codigo, nombre, duracion, modalidad, precio, descripcion, imagen, destacado, tipo_servicio_id) VALUES
    ('PL001', 'Plan pérdida de peso (1 mes)', '1 mes', 'Presencial', 65000,
     'Primera consulta, un control quincenal, plan personalizado y seguimiento entre sesiones.',
     '/img/servicio-plan.png', 1, (SELECT id FROM tipo_servicio WHERE nombre = 'Plan'));

INSERT INTO servicio (codigo, nombre, duracion, modalidad, precio, descripcion, imagen, destacado, tipo_servicio_id) VALUES
    ('PL002', 'Plan pérdida de peso (3 meses)', '3 meses', 'Presencial', 170000,
     'Primera consulta, 5 controles, 3 planes mensuales y seguimiento continuo.',
     '/img/servicio-plan.png', 0, (SELECT id FROM tipo_servicio WHERE nombre = 'Plan'));

INSERT INTO servicio (codigo, nombre, duracion, modalidad, precio, descripcion, imagen, destacado, tipo_servicio_id) VALUES
    ('PL003', 'Plan nutrición deportiva', '1 mes', 'Presencial', 70000,
     'Para quienes entrenan seguido. Incluye cálculo de requerimientos energéticos y proteicos.',
     '/img/servicio-plan.png', 0, (SELECT id FROM tipo_servicio WHERE nombre = 'Plan'));

INSERT INTO servicio (codigo, nombre, duracion, modalidad, precio, descripcion, imagen, destacado, tipo_servicio_id) VALUES
    ('PL004', 'Plan control diabetes e hipertensión', '1 mes', 'Presencial', 75000,
     'Plan adaptado para enfermedades metabólicas, coordinado con el médico tratante.',
     '/img/servicio-plan.png', 0, (SELECT id FROM tipo_servicio WHERE nombre = 'Plan'));

INSERT INTO servicio (codigo, nombre, duracion, modalidad, precio, descripcion, imagen, destacado, tipo_servicio_id) VALUES
    ('PL005', 'Plan vegetariano o vegano', '1 mes', 'Presencial', 68000,
     'Asegura un buen aporte de proteínas, hierro, vitamina B12 y calcio sin productos animales.',
     '/img/servicio-plan.png', 0, (SELECT id FROM tipo_servicio WHERE nombre = 'Plan'));

INSERT INTO servicio (codigo, nombre, duracion, modalidad, precio, descripcion, imagen, destacado, tipo_servicio_id) VALUES
    ('PL006', 'Plan alimentación infantil', '1 mes', 'Presencial', 65000,
     'Evaluación nutricional para niños de 2 a 12 años y plan según su etapa de desarrollo.',
     '/img/servicio-plan.png', 0, (SELECT id FROM tipo_servicio WHERE nombre = 'Plan'));

INSERT INTO servicio (codigo, nombre, duracion, modalidad, precio, descripcion, imagen, destacado, tipo_servicio_id) VALUES
    ('EV001', 'Antropometría completa', '20 min', 'Presencial', 18000,
     'Peso, talla, IMC, circunferencias y porcentaje de grasa corporal.',
     '/img/servicio-evaluacion.png', 0, (SELECT id FROM tipo_servicio WHERE nombre = 'Evaluación'));

INSERT INTO servicio (codigo, nombre, duracion, modalidad, precio, descripcion, imagen, destacado, tipo_servicio_id) VALUES
    ('EV002', 'Bioimpedanciometría', '15 min', 'Presencial', 12000,
     'Composición corporal: masa grasa, masa muscular, agua corporal y edad metabólica.',
     '/img/servicio-evaluacion.png', 0, (SELECT id FROM tipo_servicio WHERE nombre = 'Evaluación'));

INSERT INTO servicio (codigo, nombre, duracion, modalidad, precio, descripcion, imagen, destacado, tipo_servicio_id) VALUES
    ('EV003', 'Encuesta de hábitos alimentarios', '20 min', 'Presencial', 10000,
     'Análisis de la alimentación actual para encontrar déficits y excesos.',
     '/img/servicio-evaluacion.png', 0, (SELECT id FROM tipo_servicio WHERE nombre = 'Evaluación'));

INSERT INTO servicio (codigo, nombre, duracion, modalidad, precio, descripcion, imagen, destacado, tipo_servicio_id) VALUES
    ('EV004', 'Análisis de exámenes de laboratorio', '20 min', 'Presencial', 15000,
     'Interpretación de hemograma y perfil bioquímico y lipídico.',
     '/img/servicio-evaluacion.png', 0, (SELECT id FROM tipo_servicio WHERE nombre = 'Evaluación'));

INSERT INTO servicio (codigo, nombre, duracion, modalidad, precio, descripcion, imagen, destacado, tipo_servicio_id) VALUES
    ('TG001', 'Taller de alimentación saludable', '90 min', 'Grupal', 15000,
     'Alimentación equilibrada y lectura de etiquetas. Máximo 10 personas.',
     '/img/servicio-taller.png', 1, (SELECT id FROM tipo_servicio WHERE nombre = 'Taller'));

INSERT INTO servicio (codigo, nombre, duracion, modalidad, precio, descripcion, imagen, destacado, tipo_servicio_id) VALUES
    ('TG002', 'Taller de cocina nutritiva', '120 min', 'Grupal', 20000,
     'Preparación de recetas saludables con degustación. Máximo 8 personas.',
     '/img/servicio-taller.png', 0, (SELECT id FROM tipo_servicio WHERE nombre = 'Taller'));

INSERT INTO servicio (codigo, nombre, duracion, modalidad, precio, descripcion, imagen, destacado, tipo_servicio_id) VALUES
    ('TG003', 'Taller nutrición para deportistas', '90 min', 'Grupal', 18000,
     'Hidratación y alimentación antes y después de entrenar. Máximo 12 personas.',
     '/img/servicio-taller.png', 0, (SELECT id FROM tipo_servicio WHERE nombre = 'Taller'));

INSERT INTO nutricionista (codigo, nombre, especialidad, dias_atencion, horario, correo) VALUES
    ('NUT001', 'Carolina Fuentes', 'Obesidad y síndrome metabólico', 'Lunes, miércoles y viernes', '09:00 a 17:00', 'carolina.fuentes@nutrivida.cl'),
    ('NUT002', 'Rodrigo Sepúlveda', 'Nutrición deportiva', 'Martes, jueves y sábado', '09:00 a 14:00', 'rodrigo.sepulveda@nutrivida.cl'),
    ('NUT003', 'Daniela Morales', 'Alimentación vegetariana y vegana', 'Lunes a viernes', '08:00 a 13:00', 'daniela.morales@nutrivida.cl'),
    ('NUT004', 'Felipe Araya', 'Nutrición pediátrica y familiar', 'Martes a viernes', '14:00 a 19:00', 'felipe.araya@nutrivida.cl');
