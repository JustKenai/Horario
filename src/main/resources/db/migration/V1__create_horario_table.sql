CREATE TABLE IF NOT EXISTS horario (
    id BIGINT(20) NOT NULL AUTO_INCREMENT PRIMARY KEY,
    hora_fin date NOT NULL,
    hora_inicio date NOT NULL,
    nombre varchar(255) NOT NULL
);

INSERT INTO horario (id, hora_fin, hora_inicio, nombre) VALUES
(1, '2026-06-01', '2026-06-01', 'Horario 1'),
(2, '2026-06-01', '2026-06-01', 'Horario 2'),
(3, '2026-06-01', '2026-06-01', 'Horario 3');