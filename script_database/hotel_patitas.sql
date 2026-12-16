DROP DATABASE IF EXISTS hotel_patitas;
CREATE DATABASE hotel_patitas;

USE hotel_patitas;

CREATE TABLE dueno (
                       rut VARCHAR(10) PRIMARY KEY,
                       nombre_completo VARCHAR(100) NOT NULL,
                       telefono VARCHAR(9) NOT NULL
);

CREATE TABLE tipo (
                      id INT PRIMARY KEY AUTO_INCREMENT,
                      nombre VARCHAR(20) NOT NULL
);

CREATE TABLE mascota (
                         codigo VARCHAR(8) PRIMARY KEY,
                         nombre VARCHAR(50) NOT NULL,
                         edad INT NOT NULL,
                         peso DECIMAL(4,1) NOT NULL,
                         dias_estadia INT NOT NULL,
                         estado VARCHAR(10) NOT NULL,
                         rut_dueno VARCHAR(10) NOT NULL,
                         tamano VARCHAR(10),
                         requiere_paseo BOOLEAN,
                         tipo_pelaje VARCHAR(10),
                         es_interior BOOLEAN,
                         tamano_jaula VARCHAR(10),
                         requiere_heno BOOLEAN,
                         id_tipo INT NOT NULL
);

ALTER TABLE mascota ADD CONSTRAINT fk_mascota_dueno FOREIGN KEY (rut_dueno) REFERENCES dueno(rut);
ALTER TABLE mascota ADD CONSTRAINT fk_mascota_tipo FOREIGN KEY (id_tipo) REFERENCES tipo(id);

INSERT INTO tipo (nombre) VALUES ('PERRO');
INSERT INTO tipo (nombre) VALUES ('GATO');
INSERT INTO tipo (nombre) VALUES ('CONEJO');

INSERT INTO dueno (rut, nombre_completo, telefono) VALUES
                                                       ('11111111-1', 'Ana Pérez Soto', '911111111'),
                                                       ('22222222-2', 'Luis Rojas Díaz', '922222222'),
                                                       ('33333333-3', 'Carla Muñoz Vera', '933333333');

INSERT INTO mascota (codigo, nombre, edad, peso, dias_estadia, estado, rut_dueno, tamano, requiere_paseo, tipo_pelaje, es_interior, tamano_jaula, requiere_heno, id_tipo) VALUES
                                                                                                                                                                              ('PER-0001', 'Rocky', 5, 32.5, 4, 'Reservado', '11111111-1', 'Grande', TRUE, NULL, NULL, NULL, NULL, 1),
                                                                                                                                                                              ('PER-0002', 'Toby', 2, 8.0, 2, 'Hospedado', '22222222-2', 'Pequeño', FALSE, NULL, NULL, NULL, NULL, 1),
                                                                                                                                                                              ('GAT-0001', 'Michi', 3, 4.2, 5, 'Hospedado', '11111111-1', NULL, NULL, 'Largo', TRUE, NULL, NULL, 2),
                                                                                                                                                                              ('GAT-0002', 'Luna', 7, 3.8, 3, 'Retirado', '33333333-3', NULL, NULL, 'Corto', FALSE, NULL, NULL, 2),
                                                                                                                                                                              ('CON-0001', 'Copito', 1, 1.5, 6, 'Reservado', '33333333-3', NULL, NULL, NULL, NULL, 'Grande', TRUE, 3);
