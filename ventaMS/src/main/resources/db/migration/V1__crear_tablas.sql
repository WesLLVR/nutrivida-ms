CREATE TABLE venta (
    id INT AUTO_INCREMENT PRIMARY KEY,
    numero INT NOT NULL UNIQUE,
    fecha DATE NOT NULL,
    paciente_id INT NOT NULL,
    cliente VARCHAR(255) NOT NULL,
    run VARCHAR(255) NOT NULL,
    correo VARCHAR(255) NOT NULL,
    telefono VARCHAR(255),
    tipo_tarjeta VARCHAR(255) NOT NULL,
    tarjeta VARCHAR(255) NOT NULL,
    cuotas INT NOT NULL,
    neto INT NOT NULL,
    iva INT NOT NULL,
    total INT NOT NULL,
    estado VARCHAR(255) NOT NULL
);

CREATE TABLE detalle_venta (
    id INT AUTO_INCREMENT PRIMARY KEY,
    codigo VARCHAR(255) NOT NULL,
    nombre VARCHAR(255) NOT NULL,
    precio INT NOT NULL,
    cantidad INT NOT NULL,
    subtotal INT NOT NULL,
    venta_id INT NOT NULL,
    CONSTRAINT fk_detalle_venta FOREIGN KEY (venta_id) REFERENCES venta (id)
);
