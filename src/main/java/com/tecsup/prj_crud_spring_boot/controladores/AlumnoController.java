package com.tecsup.prj_crud_spring_boot.controladores;

import com.tecsup.prj_crud_spring_boot.modelo.entidades.Alumno;
import com.tecsup.prj_crud_spring_boot.servicios.AlumnoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Map;

@Controller
@SessionAttributes("alumno")
public class AlumnoController {
    
    @Autowired
    private AlumnoService servicio;
    
    @RequestMapping(value = "/alumnos", method = RequestMethod.GET)
    public String listar(Model model) {
        model.addAttribute("titulo", "Listado de Alumnos");
        model.addAttribute("alumnos", servicio.listar());
        return "alumno/listView";
    }
    
    @RequestMapping(value = "/alumnos/crear")
    public String crear(Map<String, Object> model) {
        Alumno alumno = new Alumno();
        model.put("alumno", alumno);
        model.put("titulo", "Formulario de Alumno");
        return "alumno/formView";
    }
    
    @RequestMapping(value = "/alumnos/crear/{id}")
    public String editar(@PathVariable(value = "id") Integer id, Map<String, Object> model) {
        Alumno alumno = null;
        if (id > 0) {
            alumno = servicio.buscar(id);
        } else {
            return "redirect:/alumnos";
        }
        model.put("alumno", alumno);
        model.put("titulo", "Editar Alumno");
        return "alumno/formView";
    }
    
    @RequestMapping(value = "/alumnos/crear", method = RequestMethod.POST)
    public String grabar(Alumno alumno, Model model, SessionStatus status, RedirectAttributes flash) {
        servicio.grabar(alumno);
        status.setComplete();
        flash.addFlashAttribute("success", "Alumno guardado exitosamente!");
        return "redirect:/alumnos";
    }
    
    @RequestMapping(value = "/alumnos/eliminar/{id}")
    public String eliminar(@PathVariable(value = "id") Integer id, RedirectAttributes flash) {
        if (id > 0) {
            servicio.eliminar(id);
            flash.addFlashAttribute("success", "Alumno eliminado exitosamente!");
        }
        return "redirect:/alumnos";
    }
}
