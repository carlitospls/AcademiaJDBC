package es.daw.academiajdbc.service;

import es.daw.academiajdbc.exception.RecursoNoEncontradoException;
import es.daw.academiajdbc.model.Profesor;
import es.daw.academiajdbc.repository.ProfesorRepository;
import es.daw.academiajdbc.repository.CursoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProfesorService {

    private final ProfesorRepository profesorRepository;
    private final CursoRepository cursoRepository;


    public List<Profesor> listar() {
        return profesorRepository.findAll();
    }

    public Profesor buscarPorId(Integer id) {
        return profesorRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe el profesor indicado"));
    }

    public Profesor crear(Profesor profesor) {
        profesor.setNombre(profesor.getNombre().trim());
        profesorRepository.save(profesor);
        return profesor;
    }

    public Profesor actualizar(Profesor profesor) {
        buscarPorId(profesor.getId());
        profesor.setNombre(profesor.getNombre().trim());
        profesorRepository.update(profesor);
        return profesor;
    }

    /**
     * Borra el profesor y devuelve cuántos cursos tenía.
     * Los cursos NO se borran aquí: lo hace la BD por el ON DELETE CASCADE.
     * Por eso hay que contarlos antes: después ya no existen.
     */
    public int borrar(Integer id) {
        buscarPorId(id);
        int numCursos = cursoRepository.countByProfesorId(id);
        profesorRepository.delete(id);
        return numCursos;
    }
}