package es.daw.academiajdbc.mapper;

import es.daw.academiajdbc.dto.CursoDto;
import es.daw.academiajdbc.model.Profesor;
import es.daw.academiajdbc.model.Curso;
import org.springframework.stereotype.Component;

/** Convierte entre CursoDto y Curso. Solo convierte: no usa servicios ni repositorios. */
@Component
public class CursoMapper {

    /** Un curso que viene de la BD ya existe: si se abre su formulario, es una edición. */
    public CursoDto toDto(Curso curso) {
        CursoDto dto = new CursoDto();
        dto.setCodigo(curso.getCodigo());
        dto.setEdicion(true);
        dto.setNombre(curso.getNombre());
        dto.setProfesorId(curso.getProfesor().getId());
        dto.setProfesorNombre(curso.getProfesor().getNombre());
        dto.setFechaInicio(curso.getFechaInicio());
        dto.setPlazas(curso.getPlazas());
        return dto;
    }

    /**
     * El Curso resultante no está completo:
     * - id es null, porque el DTO no lo lleva.
     * - El profesor solo lleva su id.
     * CursoService se encarga de completarlo.
     */
    public Curso toModelEntity(CursoDto dto) {
        Profesor profesor = new Profesor(dto.getProfesorId(), null);
        return new Curso(null, dto.getCodigo(), dto.getNombre(), profesor, dto.getFechaInicio(), dto.getPlazas());
    }
}
