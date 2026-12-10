package es.daw.academiajdbc.repository;

import es.daw.academiajdbc.dto.EstadisticaProfesorDto;
import es.daw.academiajdbc.model.Profesor;

import java.util.List;

public interface ProfesorRepository extends GenericRepository<Profesor, Integer> {
    List<EstadisticaProfesorDto> findEstadisticas();
}
