package es.daw.academiajdbc.exception;

/** Regla de negocio: no puede haber dos cursos con el mismo código. */
public class CodigoDuplicadoException extends RuntimeException {

    public CodigoDuplicadoException(String codigo) {
        super("Ya existe un curso con el código " + codigo);
    }
}