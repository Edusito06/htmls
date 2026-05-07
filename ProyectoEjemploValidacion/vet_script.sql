CREATE DATABASE IF NOT EXISTS lab_vet;
USE lab_vet;

CREATE TABLE IF NOT EXISTS especialidades (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS mascotas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    especie VARCHAR(50) NOT NULL,
    edad INT NOT NULL
);

CREATE TABLE IF NOT EXISTS citas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    mascota_id INT NOT NULL,
    especialidad_id INT NOT NULL,
    fecha DATE NOT NULL,
    motivo VARCHAR(200) NOT NULL,
    estado VARCHAR(20) DEFAULT 'Pendiente',
    FOREIGN KEY (mascota_id) REFERENCES mascotas(id),
    FOREIGN KEY (especialidad_id) REFERENCES especialidades(id)
);

-- Datos Iniciales
INSERT INTO especialidades (nombre) VALUES
('Medicina General'),
('Cardiología'),
('Dermatología'),
('Traumatología');

INSERT INTO mascotas (nombre, especie, edad) VALUES
('Firulais', 'Perro', 5),
('Michi', 'Gato', 3),
('Coco', 'Loro', 2),
('Luna', 'Perro', 1);

INSERT INTO citas (mascota_id, especialidad_id, fecha, motivo, estado) VALUES
(1, 1, '2026-06-15', 'Chequeo anual', 'Pendiente'),
(2, 3, '2026-06-20', 'Alergia en la piel', 'Pendiente');
