CREATE TABLE ficha (
    id INT AUTO_INCREMENT PRIMARY KEY,
    paciente_id INT NOT NULL,
    nutricionista_id INT NOT NULL,
    fecha DATE NOT NULL,
    peso DOUBLE NOT NULL,
    talla DOUBLE NOT NULL,
    cintura DOUBLE,
    imc DOUBLE NOT NULL,
    observaciones VARCHAR(500),
    plan_alimenticio VARCHAR(1000)
);
