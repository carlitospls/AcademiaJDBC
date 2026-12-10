package es.daw.academiajdbc.exception;

public class SinMatriculasException extends RuntimeException {
    public SinMatriculasException(String nombreCurso) {
        super("El curso "+ nombreCurso + " no tiene matriculas que anular.");
    }
}
