package es.daw.academiajdbc.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/** Fila del informe de estadísticas: resultado de una consulta, no una entidad. */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EstadisticaProfesorDto {

    private String nombre;
    private int numCursos;
    private int totalPlazas;
}