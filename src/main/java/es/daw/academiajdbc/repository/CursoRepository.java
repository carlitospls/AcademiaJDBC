package es.daw.academiajdbc.repository;

import es.daw.academiajdbc.model.Curso;

import java.util.List;
import java.util.Optional;

public interface CursoRepository extends GenericRepository<Curso, Integer> {

    /** El código es la clave de negocio: el usuario identifica los cursos por él. */
    Optional<Curso> findByCodigo(String codigo);

    /** Cuántos cursos tiene un profesor. Lo usa ProfesorService antes de borrar. */
    int countByProfesorId(Integer profesorId);

}