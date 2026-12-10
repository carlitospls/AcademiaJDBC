package es.daw.academiajdbc.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * Datos del curso entre la vista y el controlador.
 *
 * - No lleva id: el id del curso no se publica nunca.
 * - edicion: false = alta, true = edición. Viaja oculto en el formulario.
 * - profesorId: lo que envía el select.
 * - profesorNombre: solo para mostrar en el listado.
 */
@Data
@NoArgsConstructor
public class CursoDto {

    // Con @NotNull + @Pattern, un campo vacío da un único error.
    // Con @NotBlank + @Pattern saldrían dos errores a la vez.
    @NotNull(message = "{curso.codigo.formato}")
    @Pattern(regexp = "\\d{6}", message = "{curso.codigo.formato}")
    private String codigo;

    private boolean edicion;

    @NotBlank(message = "{curso.nombre.obligatorio}")
    @Size(max = 150, message = "{curso.nombre.tamanio}")
    private String nombre;

    @NotNull(message = "{curso.profesor.obligatorio}")
    private Integer profesorId;

    private String profesorNombre;

    // El navegador envía la fecha como 2026-11-03.
    // @DateTimeFormat le indica a Spring ese formato, tanto al recibir el dato
    // como al escribirlo en el <input type="date"> al editar.
    @NotNull(message = "{curso.fecha.obligatoria}")
    @PastOrPresent(message = "{curso.fecha.futura}")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate fechaInicio;

    @NotNull(message = "{curso.plazas.obligatorias}")
    @Min(value = 0, message = "El valor debe estar entre 0 y 30")
    @Max(value = 30, message = "El valor debe estar entre 0 y 30")
    private Integer plazas;
}
