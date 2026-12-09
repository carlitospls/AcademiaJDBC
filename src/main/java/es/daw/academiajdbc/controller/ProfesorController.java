package es.daw.academiajdbc.controller;

import es.daw.academiajdbc.dto.ProfesorDto;
import es.daw.academiajdbc.mapper.ProfesorMapper;
import es.daw.academiajdbc.model.Profesor;
import es.daw.academiajdbc.service.ProfesorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/profesores")
@RequiredArgsConstructor
public class ProfesorController {

    private final ProfesorService profesorService;
    private final ProfesorMapper profesorMapper;

    @GetMapping
    public String listar(Model model) {
        List<ProfesorDto> profesores = profesorService.listar().stream()
                .map(profesorMapper::toDto)
                .toList();
        model.addAttribute("profesores", profesores);
        return "profesores/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("profesorDto", new ProfesorDto());
        return "profesores/formulario";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        Profesor profesor = profesorService.buscarPorId(id);   // 404 si no existe
        model.addAttribute("profesorDto", profesorMapper.toDto(profesor));
        return "profesores/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute ProfesorDto profesorDto,
                          BindingResult result,
                          RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            return "profesores/formulario";
        }

        Profesor profesor = profesorMapper.toModelEntity(profesorDto);

        if (profesorDto.getId() == null) {
            Profesor creado = profesorService.crear(profesor);
            redirectAttributes.addFlashAttribute("mensaje",
                    "Profesor " + creado.getNombre() + " creado");
        } else {
            Profesor actualizado = profesorService.actualizar(profesor);
            redirectAttributes.addFlashAttribute("mensaje",
                    "Profesor " + actualizado.getNombre() + " actualizado");
        }

        return "redirect:/profesores";
    }

    @PostMapping("/borrar/{id}")
    public String borrar(@PathVariable Integer id,
                         RedirectAttributes redirectAttributes) {
        String nombre = profesorService.buscarPorId(id).getNombre();
        int numCursos = profesorService.borrar(id);

        String cursos = numCursos == 1 ? "1 curso" : numCursos + " cursos";
        redirectAttributes.addFlashAttribute("mensaje",
                "Profesor " + nombre + " borrado junto con " + cursos);

        return "redirect:/profesores";
    }
}