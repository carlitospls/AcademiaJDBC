package es.daw.academiajdbc.exception;

import es.daw.academiajdbc.model.Curso;

public class NoHayPlazasException extends RuntimeException {
    public NoHayPlazasException(String nombreCurso) {
        super("El curso "+ nombreCurso +" no tiene plazas disponibles.");
    }
}
