package es.daw.academiajdbc.controller;

import es.daw.academiajdbc.dto.CursoDto;
import es.daw.academiajdbc.dto.FiltroCursosDto;
import es.daw.academiajdbc.service.EstadisticaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping()
@RequiredArgsConstructor
public class EstadisticaController {

    private final EstadisticaService estadisticaService;

    @GetMapping("/estadisticas")
    public String listar(Model model) {

        model.addAttribute("estadisticas", estadisticaService.listar());
        return "estadisticas";
    }
}
