package es.daw.academiajdbc.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * Fila de la tabla CURSO.
 *
 * - id: clave técnica. Se usa internamente y no se publica.
 * - codigo: clave de negocio. Es lo que ve el usuario y lo que viaja en las URL.
 * - profesor: objeto completo, no el INT de la columna profesor_id.
 * - fechaInicio: LocalDate, una fecha sin hora ni zona horaria,
 *   que es el equivalente en Java al tipo DATE de la base de datos.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Curso {

    private Integer id;
    private String codigo;
    private String nombre;
    private Profesor profesor;
    private LocalDate fechaInicio;
    private Integer plazas;

}
