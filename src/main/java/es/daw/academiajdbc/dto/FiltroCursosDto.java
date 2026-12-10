package es.daw.academiajdbc.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;
import lombok.NoArgsConstructor;

/** Filtros del listado de cursos. Todos son opcionales. */
@Data
@NoArgsConstructor
public class FiltroCursosDto {

    private Integer profesorId;

    @Min(value = 1000, message = "{filtro.anio.rango}")
    @Max(value = 2100, message = "{filtro.anio.rango}")
    private Integer anioDesde;

    @Min(value = 1000, message = "{filtro.anio.rango}")
    @Max(value = 2100, message = "{filtro.anio.rango}")
    private Integer anioHasta;

    private String nombre;

    @Min(value = 1, message = "Número máximo de cursos, entre 1 y 50")
    @Max(value = 50, message = "Número máximo de cursos, entre 1 y 50")
    private Integer limite;

    private String orden;

    private boolean antiguos;

    private boolean conPlazas;



}