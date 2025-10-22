package com.tecsup.prj_crud_spring_boot.servicios;

import com.tecsup.prj_crud_spring_boot.modelo.entidades.Alumno;

import java.util.List;

public interface AlumnoService {
    
    public List<Alumno> listar();
    
    public void grabar(Alumno alumno);
    
    public Alumno buscar(Integer id);
    
    public void eliminar(Integer id);
    
}
