package es.daw.academiajdbc.controller;

import es.daw.academiajdbc.dto.ProfesorDto;
import es.daw.academiajdbc.dto.FiltroCursosDto;
import es.daw.academiajdbc.dto.CursoDto;
import es.daw.academiajdbc.exception.CodigoDuplicadoException;
import es.daw.academiajdbc.exception.NoHayPlazasException;
import es.daw.academiajdbc.exception.SinMatriculasException;
import es.daw.academiajdbc.mapper.ProfesorMapper;
import es.daw.academiajdbc.mapper.CursoMapper;
import es.daw.academiajdbc.model.Curso;
import es.daw.academiajdbc.service.ProfesorService;
import es.daw.academiajdbc.service.CursoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/cursos")
@RequiredArgsConstructor
public class CursoController {

    private final CursoService cursoService;
    private final ProfesorService profesorService;
    private final CursoMapper cursoMapper;
    private final ProfesorMapper profesorMapper;

    /** Disponible en todas las vistas de este controlador, también al volver con errores. */
    @ModelAttribute("profesores")
    public List<ProfesorDto> profesores() {
        return profesorService.listar().stream()
                .map(profesorMapper::toDto)
                .toList();
    }

    // READ: listado con filtros opcionales
    @GetMapping
    public String listar(@Valid @ModelAttribute("filtro") FiltroCursosDto filtro,
                         BindingResult result,
                         Model model) {

        Integer desde = filtro.getAnioDesde();
        Integer hasta = filtro.getAnioHasta();
        boolean antiguos = filtro.isAntiguos();
        if (desde != null && hasta != null && hasta < desde) {
            result.rejectValue("anioHasta", "filtro.rango.invalido");
        }

        // Con errores no se añade "cursos": la vista no muestra la tabla
        if (!result.hasErrors()) {
            List<CursoDto> cursos = cursoService.buscar(filtro.getProfesorId(), desde, hasta,filtro.getNombre(),filtro.getLimite(), filtro.getOrden(), antiguos, filtro.isConPlazas()).stream()
                    .map(cursoMapper::toDto)
                    .toList();
            model.addAttribute("cursos", cursos);
        }

        return "cursos/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("cursoDto", new CursoDto());
        return "cursos/formulario";
    }

    @GetMapping("/editar/{codigo}")
    public String editar(@PathVariable String codigo, Model model) {
        Curso curso = cursoService.buscarPorCodigo(codigo);   // 404 si no existe
        model.addAttribute("cursoDto", cursoMapper.toDto(curso));
        return "cursos/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute CursoDto cursoDto,
                          BindingResult result,
                          RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            return "cursos/formulario";
        }

        Curso curso = cursoMapper.toModelEntity(cursoDto);

        if (cursoDto.isEdicion()) {
            Curso actualizado = cursoService.actualizar(curso);
            redirectAttributes.addFlashAttribute("mensaje",
                    "Curso " + actualizado.getNombre() + " actualizado");
        } else {
            try {
                Curso creado = cursoService.crear(curso);
                redirectAttributes.addFlashAttribute("mensaje",
                        "Curso " + creado.getNombre() + " creado");
            } catch (CodigoDuplicadoException e) {
                // Regla de negocio: se muestra junto al campo, sin perder los datos
                result.rejectValue("codigo", "curso.codigo.duplicado");
                return "cursos/formulario";
            }
        }

        return "redirect:/cursos";
    }

    @PostMapping("/borrar/{codigo}")
    public String borrar(@PathVariable String codigo,
                         RedirectAttributes redirectAttributes) {
        cursoService.borrar(codigo);
        redirectAttributes.addFlashAttribute("mensaje", "Curso con código " + codigo + " borrado");
        return "redirect:/cursos";
    }
    @PostMapping("/matricular/{codigo}")
    public String matricular(@PathVariable String codigo,
                         RedirectAttributes redirectAttributes) {

        try {
            Curso curso = cursoService.matricular(codigo);
            redirectAttributes.addFlashAttribute("mensaje", "Matrícula en " + curso.getNombre() + " realizada. Quedan "+ curso.getPlazas() +" libres");
        }catch (NoHayPlazasException e) {
            redirectAttributes.addFlashAttribute("error",e.getMessage());
        }

        return "redirect:/cursos";
    }
    @PostMapping("/anular/{codigo}")
    public String anular(@PathVariable String codigo,
                             RedirectAttributes redirectAttributes) {

        try {
            Curso curso = cursoService.anular(codigo);
            redirectAttributes.addFlashAttribute("mensaje", "Anulada una matrícula en " + curso.getNombre() + ". Quedan "+ curso.getPlazas() +"plazas libres");
        }catch (SinMatriculasException e) {
            redirectAttributes.addFlashAttribute("error",e.getMessage());
        }

        return "redirect:/cursos";
    }
}