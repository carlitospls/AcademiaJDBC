-- Profesores (Eva Domingo no tiene cursos: es el caso 0..N)
INSERT INTO profesor (nombre) VALUES ('Marta Sanz');      -- 1
INSERT INTO profesor (nombre) VALUES ('Iván Robles');     -- 2
INSERT INTO profesor (nombre) VALUES ('Clara Fuentes');   -- 3
INSERT INTO profesor (nombre) VALUES ('Jaime Ortega');    -- 4
INSERT INTO profesor (nombre) VALUES ('Lidia Pons');      -- 5
INSERT INTO profesor (nombre) VALUES ('Ángel Ruiz');      -- 6
INSERT INTO profesor (nombre) VALUES ('Beatriz Lara');    -- 7
INSERT INTO profesor (nombre) VALUES ('Tomás Gil');       -- 8
INSERT INTO profesor (nombre) VALUES ('Eva Domingo');     -- 9

-- Cursos
INSERT INTO curso (codigo, nombre, profesor_id, fecha_inicio, plazas) VALUES ('100101', 'Java desde cero', 1, '2015-02-09', 12);
INSERT INTO curso (codigo, nombre, profesor_id, fecha_inicio, plazas) VALUES ('100118', 'Diseño web con HTML', 2, '2016-09-12', 0);
INSERT INTO curso (codigo, nombre, profesor_id, fecha_inicio, plazas) VALUES ('100125', 'Bases de datos SQL', 3, '2017-03-06', 25);
INSERT INTO curso (codigo, nombre, profesor_id, fecha_inicio, plazas) VALUES ('100132', 'Inglés técnico', 4, '2018-10-01', 8);
INSERT INTO curso (codigo, nombre, profesor_id, fecha_inicio, plazas) VALUES ('100149', 'Excel avanzado', 5, '2019-01-14', 30);
INSERT INTO curso (codigo, nombre, profesor_id, fecha_inicio, plazas) VALUES ('100156', 'Redes y seguridad', 1, '2020-04-20', 5);
INSERT INTO curso (codigo, nombre, profesor_id, fecha_inicio, plazas) VALUES ('100163', 'Python para datos', 6, '2020-11-02', 0);
INSERT INTO curso (codigo, nombre, profesor_id, fecha_inicio, plazas) VALUES ('100170', 'Linux básico', 7, '2021-05-17', 18);
INSERT INTO curso (codigo, nombre, profesor_id, fecha_inicio, plazas) VALUES ('100187', 'Spring Boot', 3, '2022-02-07', 12);
INSERT INTO curso (codigo, nombre, profesor_id, fecha_inicio, plazas) VALUES ('100194', 'Marketing digital', 8, '2022-06-13', 3);
INSERT INTO curso (codigo, nombre, profesor_id, fecha_inicio, plazas) VALUES ('100200', 'Fotografía digital', 2, '2022-10-03', 22);
INSERT INTO curso (codigo, nombre, profesor_id, fecha_inicio, plazas) VALUES ('100217', 'Contabilidad básica', 5, '2023-01-16', 30);
INSERT INTO curso (codigo, nombre, profesor_id, fecha_inicio, plazas) VALUES ('100224', 'JavaScript moderno', 4, '2023-04-24', 7);
INSERT INTO curso (codigo, nombre, profesor_id, fecha_inicio, plazas) VALUES ('100231', 'Atención al cliente', 6, '2023-09-11', 0);
INSERT INTO curso (codigo, nombre, profesor_id, fecha_inicio, plazas) VALUES ('100248', 'Docker y contenedores', 7, '2024-01-22', 15);
INSERT INTO curso (codigo, nombre, profesor_id, fecha_inicio, plazas) VALUES ('100255', 'Ofimática', 8, '2024-05-06', 9);
INSERT INTO curso (codigo, nombre, profesor_id, fecha_inicio, plazas) VALUES ('100262', 'Inteligencia artificial', 1, '2024-10-07', 25);
INSERT INTO curso (codigo, nombre, profesor_id, fecha_inicio, plazas) VALUES ('100279', 'Cocina saludable', 2, '2025-03-03', 4);
INSERT INTO curso (codigo, nombre, profesor_id, fecha_inicio, plazas) VALUES ('100286', 'Git y GitHub', 3, '2025-06-16', 1);
INSERT INTO curso (codigo, nombre, profesor_id, fecha_inicio, plazas) VALUES ('100293', 'Diseño gráfico', 4, '2026-01-12', 10);
INSERT INTO curso (codigo, nombre, profesor_id, fecha_inicio, plazas) VALUES ('100309', 'React', 5, '2026-09-14', 20);
