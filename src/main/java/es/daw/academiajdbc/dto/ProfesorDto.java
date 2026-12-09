package es.daw.academiajdbc.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Datos del profesor entre la vista y el controlador.
 * El id viaja porque el profesor no tiene clave de negocio: lo necesitan las URL
 * de edición y borrado y el value del select. Nunca se muestra como dato.
 */
@Data
@NoArgsConstructor
public class ProfesorDto {

    private Integer id;      // null = alta, con valor = edición

    @NotBlank(message = "{profesor.nombre.obligatorio}")
    @Size(max = 100, message = "{profesor.nombre.tamanio}")
    private String nombre;
}