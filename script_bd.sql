CREATE DATABASE IF NOT EXISTS fcb_proyecto_sexta;
USE fcb_proyecto_sexta;

CREATE TABLE ventana_mercado (
    codigo_ventana VARCHAR(20) PRIMARY KEY,
    temporada VARCHAR(15) NOT NULL,
    fase VARCHAR(20) NOT NULL,
    presupuesto_maximo DOUBLE NOT NULL
);

CREATE TABLE refuerzo (
    codigo_registro VARCHAR(10) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    costo_base DOUBLE NOT NULL,
    prioridad VARCHAR(15) NOT NULL,
    estado VARCHAR(20) NOT NULL,
    tipo_refuerzo VARCHAR(30) NOT NULL,
    codigo_ventana VARCHAR(20) NOT NULL,
    posicion VARCHAR(30) NULL,
    edad INT NULL,
    area VARCHAR(40) NULL,
    cantidad_unidades INT NULL,
    especialidad VARCHAR(40) NULL,
    anios_experiencia INT NULL,
    CONSTRAINT fk_ventana_refuerzo FOREIGN KEY (codigo_ventana) 
        REFERENCES ventana_mercado(codigo_ventana)
);

INSERT INTO ventana_mercado VALUES 
('VER2026', '2026-2027', 'Verano', 180.0),
('INV2027', '2026-2027', 'Invierno', 65.0);
