package com.tecsup.prj_crud_spring_boot.controladores;

import com.tecsup.prj_crud_spring_boot.modelo.entidades.Curso;
import com.tecsup.prj_crud_spring_boot.servicios.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.validation.Valid;

import java.util.Map;

@Controller
@SessionAttributes("curso")
public class CursoController {
    
    @Autowired
    private CursoService servicio;
    
    @RequestMapping(value = "/listar", method = RequestMethod.GET)
    public String listar(Model model) {
        model.addAttribute("titulo", "Listado de Cursos CJAVA");
        model.addAttribute("cursos", servicio.listar());
        return "listView";
    }
    
    @RequestMapping(value = "/crear")
    public String crear(Map<String, Object> model) {
        Curso curso = new Curso();
        model.put("curso", curso);
        model.put("titulo", "Formulario de Curso");
        return "formView";
    }
    
    @RequestMapping(value = "/crear/{id}")
    public String editar(@PathVariable(value = "id") Integer id, Map<String, Object> model) {
        Curso curso = null;
        if (id > 0) {
            curso = servicio.buscar(id);
        } else {
            return "redirect:/listar";
        }
        model.put("curso", curso);
        model.put("titulo", "Editar Curso");
        return "formView";
    }
    
    @RequestMapping(value = "/crear", method = RequestMethod.POST)
    public String grabar(Curso curso, Model model, SessionStatus status, RedirectAttributes flash) {
        servicio.grabar(curso);
        status.setComplete();
        flash.addFlashAttribute("success", "Curso guardado exitosamente!");
        return "redirect:/listar";
    }
    
    @RequestMapping(value = "/eliminar/{id}")
    public String eliminar(@PathVariable(value = "id") Integer id) {
        if (id > 0) {
            servicio.eliminar(id);
        }
        return "redirect:/listar";
    }
    
    @RequestMapping(value = "/", method = RequestMethod.GET)
    public String inicio(Model model) {
        model.addAttribute("titulo", "Inicio - Sistema de Gestión de Cursos");
        return "index";
    }
}
