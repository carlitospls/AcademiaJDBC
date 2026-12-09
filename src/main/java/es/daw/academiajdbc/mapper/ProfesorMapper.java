package es.daw.academiajdbc.mapper;

import es.daw.academiajdbc.dto.ProfesorDto;
import es.daw.academiajdbc.model.Profesor;
import org.springframework.stereotype.Component;

/** Convierte entre ProfesorDto y Profesor. Solo convierte: no usa servicios ni repositorios. */
@Component
public class ProfesorMapper {

    public ProfesorDto toDto(Profesor profesor) {
        ProfesorDto dto = new ProfesorDto();
        dto.setId(profesor.getId());
        dto.setNombre(profesor.getNombre());
        return dto;
    }

    public Profesor toModelEntity(ProfesorDto dto) {
        return new Profesor(dto.getId(), dto.getNombre());
    }
}
