package es.daw.academiajdbc.service;

import es.daw.academiajdbc.dto.EstadisticaProfesorDto;
import es.daw.academiajdbc.repository.ProfesorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EstadisticaService {

    private final ProfesorRepository profesorRepository;

    public List<EstadisticaProfesorDto> listar() {
        return profesorRepository.findEstadisticas();
    }
}
