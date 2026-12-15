CREATE TABLE tipo_servicio (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE servicio (
    id INT AUTO_INCREMENT PRIMARY KEY,
    codigo VARCHAR(255) NOT NULL UNIQUE,
    nombre VARCHAR(255) NOT NULL,
    duracion VARCHAR(255) NOT NULL,
    modalidad VARCHAR(255) NOT NULL,
    precio INT NOT NULL,
    descripcion VARCHAR(300) NOT NULL,
    imagen VARCHAR(255),
    destacado BIT(1) NOT NULL,
    tipo_servicio_id INT NOT NULL,
    CONSTRAINT fk_servicio_tipo FOREIGN KEY (tipo_servicio_id) REFERENCES tipo_servicio (id)
);

CREATE TABLE nutricionista (
    id INT AUTO_INCREMENT PRIMARY KEY,
    codigo VARCHAR(255) NOT NULL UNIQUE,
    nombre VARCHAR(255) NOT NULL,
    especialidad VARCHAR(255) NOT NULL,
    dias_atencion VARCHAR(255) NOT NULL,
    horario VARCHAR(255) NOT NULL,
    correo VARCHAR(255) NOT NULL UNIQUE
);
