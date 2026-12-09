package es.daw.academiajdbc.service;

import es.daw.academiajdbc.exception.CodigoDuplicadoException;
import es.daw.academiajdbc.exception.RecursoNoEncontradoException;
import es.daw.academiajdbc.model.Profesor;
import es.daw.academiajdbc.model.Curso;
import es.daw.academiajdbc.repository.ProfesorRepository;
import es.daw.academiajdbc.repository.CursoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CursoService {

    private final CursoRepository cursoRepository;
    private final ProfesorRepository profesorRepository;



    /** Todos los filtros son opcionales. */
    /** Todos los filtros son opcionales: si llega null, ese filtro no se aplica. */
    public List<Curso> buscar(Integer profesorId, Integer anioDesde, Integer anioHasta) {
        return cursoRepository.findAll().stream()
                .filter(c -> profesorId == null || c.getProfesor().getId().equals(profesorId))
                .filter(c -> anioDesde == null || c.getFechaInicio().getYear() >= anioDesde)
                .filter(c -> anioHasta == null || c.getFechaInicio().getYear() <= anioHasta)
                .toList();
    }

    public Curso buscarPorCodigo(String codigo) {
        return cursoRepository.findByCodigo(codigo)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe el curso con código " + codigo));
    }

    public Curso crear(Curso curso) {
        // Regla de negocio: el código no se puede repetir
        if (cursoRepository.findByCodigo(curso.getCodigo()).isPresent()) {
            throw new CodigoDuplicadoException(curso.getCodigo());
        }
        prepararParaGuardar(curso);
        cursoRepository.save(curso);
        return curso;
    }

    /**
     * El curso llega del mapper sin id, porque el DTO no lo lleva.
     * Lo localizamos por código para recuperar su id, que es lo que usa el repositorio.
     */
    public Curso actualizar(Curso curso) {
        Curso existente = buscarPorCodigo(curso.getCodigo());
        curso.setId(existente.getId());
        prepararParaGuardar(curso);
        cursoRepository.update(curso);
        return curso;
    }

    public void borrar(String codigo) {
        Curso curso = buscarPorCodigo(codigo);
        cursoRepository.delete(curso.getId());
    }

    // Reglas comunes a crear y actualizar
    private void prepararParaGuardar(Curso curso) {
        curso.setNombre(curso.getNombre().trim());

        // Regla de negocio: el profesor tiene que existir
        Integer profesorId = curso.getProfesor().getId();
        Profesor profesor = profesorRepository.findById(profesorId)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe el profesor indicado"));
        curso.setProfesor(profesor);   // ahora lleva también el nombre
    }
}