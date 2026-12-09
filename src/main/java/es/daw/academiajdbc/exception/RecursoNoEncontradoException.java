package es.daw.academiajdbc.exception;

/** Se pide un curso o un profesor que no existe. */
public class RecursoNoEncontradoException extends RuntimeException {

    public RecursoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
