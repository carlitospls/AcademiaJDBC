-- Se borran en orden inverso a las dependencias (primero la tabla "hija")
DROP TABLE IF EXISTS curso;
DROP TABLE IF EXISTS profesor;

-- Tabla "padre": lado 1 de la relación
CREATE TABLE profesor (
                       id     INT          AUTO_INCREMENT PRIMARY KEY,
                       nombre VARCHAR(100) NOT NULL
);

-- Tabla "hija": lado N de la relación (cada curso tiene UN profesor)
CREATE TABLE curso (
                       id                INT          AUTO_INCREMENT PRIMARY KEY,  -- clave técnica: no se publica
                       codigo              VARCHAR(6)  NOT NULL,                    -- clave de negocio: se guarda como texto
                       nombre            VARCHAR(150) NOT NULL,
                       profesor_id          INT          NOT NULL,
                       fecha_inicio DATE         NOT NULL,
                       plazas               INT NOT NULL,
                           CONSTRAINT uq_curso_codigo UNIQUE (codigo),
    -- ON DELETE CASCADE: al borrar un profesor, la BD borra también sus cursos.
    -- Sin esta cláusula, el DELETE de un profesor con cursos daría un error de integridad.
                       CONSTRAINT fk_curso_profesor
                           FOREIGN KEY (profesor_id) REFERENCES profesor (id) ON DELETE CASCADE
);