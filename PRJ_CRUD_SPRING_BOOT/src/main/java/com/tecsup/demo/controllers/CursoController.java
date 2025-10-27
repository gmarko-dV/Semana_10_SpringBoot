package com.tecsup.demo.controllers;

import com.tecsup.demo.domain.entities.Curso;
import com.tecsup.demo.services.CursoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

import java.util.Map;

@Controller
@SessionAttributes("curso")
public class CursoController {

    @Autowired
    CursoService cursoService;

    // 1. Listar Cursos
    @RequestMapping(value = "/listar", method = RequestMethod.GET)
    public String listarCurso(Model model) {
        model.addAttribute("cursos", cursoService.listar());
        return "listar";
    }

    // 2. Mostrar Formulario para Creación (GET)
    @GetMapping(value = "/form")
    public String crear(Map<String, Object> model) {
        Curso curso = new Curso();
        model.put("curso", curso);
        return "form";
    }

    // 3. Procesar Formulario para Guardar/Editar (POST)
    @RequestMapping(value = "/form", method = RequestMethod.POST)
    public String grabar(@Valid Curso curso, BindingResult result, Model model, SessionStatus status) {
        if (result.hasErrors()) {
            return "form";
        }

        cursoService.grabar(curso);
        status.setComplete(); // Limpia el objeto 'curso' de la sesión
        return "redirect:/listar";
    }

    // 4. Buscar Curso para Editar (GET con ID)
    @RequestMapping(value = "/form/{id}", method = RequestMethod.GET)
    public String editar(@PathVariable(value = "id") Integer id, Map<String, Object> model) {
        Curso curso = null;

        if (id > 0) {
            curso = cursoService.buscar(id);
        }

        if (curso == null) {
            return "redirect:/listar";
        }

        model.put("curso", curso);
        return "form";
    }

    // 5. Eliminar Curso (GET con ID)
    @RequestMapping(value = "/eliminar/{id}", method = RequestMethod.GET)
    public String eliminar(@PathVariable(value = "id") Integer id) {
        if (id > 0) {
            cursoService.eliminar(id);
        }
        return "redirect:/listar";
    }

    // 6. Exportar (PDF/XLS)
    @GetMapping(value = "/ver", produces = {"application/pdf", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"})
    public String ver(Model model) {
        model.addAttribute("cursos", cursoService.listar());
        model.addAttribute("titulo", "Lista de Cursos");
        return "curso/ver";
    }
}