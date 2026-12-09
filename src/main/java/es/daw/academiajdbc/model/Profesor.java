package es.daw.academiajdbc.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Fila de la tabla PROFESOR.
 * POJO sin anotaciones: ni de persistencia ni de validación.
 * Las validaciones del formulario están en ProfesorDto.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Profesor {

    private Integer id;
    private String nombre;
}