INSERT INTO rol (nombre) VALUES
    ('ADMINISTRADOR'),
    ('NUTRICIONISTA'),
    ('PACIENTE');

INSERT INTO region (nombre) VALUES
    ('Valparaíso'),
    ('Metropolitana'),
    ('Biobío'),
    ('La Araucanía'),
    ('Los Lagos');

INSERT INTO comuna (nombre, region_id) VALUES ('Valparaíso', (SELECT id FROM region WHERE nombre = 'Valparaíso'));
INSERT INTO comuna (nombre, region_id) VALUES ('Viña del Mar', (SELECT id FROM region WHERE nombre = 'Valparaíso'));
INSERT INTO comuna (nombre, region_id) VALUES ('Quilpué', (SELECT id FROM region WHERE nombre = 'Valparaíso'));
INSERT INTO comuna (nombre, region_id) VALUES ('Santiago', (SELECT id FROM region WHERE nombre = 'Metropolitana'));
INSERT INTO comuna (nombre, region_id) VALUES ('Providencia', (SELECT id FROM region WHERE nombre = 'Metropolitana'));
INSERT INTO comuna (nombre, region_id) VALUES ('Maipú', (SELECT id FROM region WHERE nombre = 'Metropolitana'));
INSERT INTO comuna (nombre, region_id) VALUES ('Puente Alto', (SELECT id FROM region WHERE nombre = 'Metropolitana'));
INSERT INTO comuna (nombre, region_id) VALUES ('Concepción', (SELECT id FROM region WHERE nombre = 'Biobío'));
INSERT INTO comuna (nombre, region_id) VALUES ('Talcahuano', (SELECT id FROM region WHERE nombre = 'Biobío'));
INSERT INTO comuna (nombre, region_id) VALUES ('Los Ángeles', (SELECT id FROM region WHERE nombre = 'Biobío'));
INSERT INTO comuna (nombre, region_id) VALUES ('Temuco', (SELECT id FROM region WHERE nombre = 'La Araucanía'));
INSERT INTO comuna (nombre, region_id) VALUES ('Padre Las Casas', (SELECT id FROM region WHERE nombre = 'La Araucanía'));
INSERT INTO comuna (nombre, region_id) VALUES ('Villarrica', (SELECT id FROM region WHERE nombre = 'La Araucanía'));
INSERT INTO comuna (nombre, region_id) VALUES ('Pucón', (SELECT id FROM region WHERE nombre = 'La Araucanía'));
INSERT INTO comuna (nombre, region_id) VALUES ('Puerto Montt', (SELECT id FROM region WHERE nombre = 'Los Lagos'));
INSERT INTO comuna (nombre, region_id) VALUES ('Osorno', (SELECT id FROM region WHERE nombre = 'Los Lagos'));
INSERT INTO comuna (nombre, region_id) VALUES ('Castro', (SELECT id FROM region WHERE nombre = 'Los Lagos'));

INSERT INTO usuario (run, nombre, apellidos, correo, clave, telefono, direccion, activo, comuna_id, rol_id) VALUES
    ('212345679', 'Javiera', 'Contreras Núñez', 'admin@nutrivida.cl',
     '$2a$10$DiaMYQPwhOQSuK7o1g4KzefvLNkleblC4ImcJC7c92IQxWxUV9cLm',
     '912345678', 'Manuel Montt 210', 1,
     (SELECT id FROM comuna WHERE nombre = 'Temuco'), (SELECT id FROM rol WHERE nombre = 'ADMINISTRADOR'));

INSERT INTO usuario (run, nombre, apellidos, correo, clave, telefono, direccion, activo, comuna_id, rol_id) VALUES
    ('198765430', 'Matías', 'Vergara Soto', 'usuario@correo.cl',
     '$2a$10$RcTxb6kEwXoG7xfS8PCHAOTMdVkB8/NX03Mur8sxlQL7/T8rOCQ2m',
     '987654321', 'Los Robles 145', 1,
     (SELECT id FROM comuna WHERE nombre = 'Villarrica'), (SELECT id FROM rol WHERE nombre = 'PACIENTE'));

INSERT INTO usuario (run, nombre, apellidos, correo, clave, telefono, direccion, activo, comuna_id, rol_id) VALUES
    ('156789012', 'Carolina', 'Fuentes Mella', 'carolina.fuentes@nutrivida.cl',
     '$2a$10$CzgDmA8ZnPJ/G1ORHE1bt.nCxYYQNbl3CSMeGj2FQ0c9WDgCHoxp2',
     '911111111', 'Av. Alemania 0450', 1,
     (SELECT id FROM comuna WHERE nombre = 'Temuco'), (SELECT id FROM rol WHERE nombre = 'NUTRICIONISTA'));

INSERT INTO usuario (run, nombre, apellidos, correo, clave, telefono, direccion, activo, comuna_id, rol_id) VALUES
    ('167890124', 'Rodrigo', 'Sepúlveda Arce', 'rodrigo.sepulveda@nutrivida.cl',
     '$2a$10$HrpHQlrExaQLTKfWiX920uAEsRsGewDNy.P2V6.2uT7Q24F1Oh/xm',
     '922222222', 'Av. Alemania 0450', 1,
     (SELECT id FROM comuna WHERE nombre = 'Temuco'), (SELECT id FROM rol WHERE nombre = 'NUTRICIONISTA'));

INSERT INTO usuario (run, nombre, apellidos, correo, clave, telefono, direccion, activo, comuna_id, rol_id) VALUES
    ('178901236', 'Daniela', 'Morales Castro', 'daniela.morales@nutrivida.cl',
     '$2a$10$tSD2A7WJFz9sz8K/9kYPL./mxNGq5P8gfmPWoayhqq2c4Cotdy6SK',
     '933333333', 'Av. Alemania 0450', 1,
     (SELECT id FROM comuna WHERE nombre = 'Temuco'), (SELECT id FROM rol WHERE nombre = 'NUTRICIONISTA'));

INSERT INTO usuario (run, nombre, apellidos, correo, clave, telefono, direccion, activo, comuna_id, rol_id) VALUES
    ('189012348', 'Felipe', 'Araya Rojas', 'felipe.araya@nutrivida.cl',
     '$2a$10$NACOjJpiPIQwymHL4ueeY.ymZF5Hgoon19edpaS0fLktMJmBqNb5q',
     '944444444', 'Av. Alemania 0450', 1,
     (SELECT id FROM comuna WHERE nombre = 'Temuco'), (SELECT id FROM rol WHERE nombre = 'NUTRICIONISTA'));
