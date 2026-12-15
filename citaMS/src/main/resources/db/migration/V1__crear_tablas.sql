CREATE TABLE cita (
    id INT AUTO_INCREMENT PRIMARY KEY,
    paciente_id INT NOT NULL,
    nutricionista_id INT NOT NULL,
    fecha DATE NOT NULL,
    hora VARCHAR(255) NOT NULL,
    motivo VARCHAR(300) NOT NULL,
    estado VARCHAR(255) NOT NULL
);
