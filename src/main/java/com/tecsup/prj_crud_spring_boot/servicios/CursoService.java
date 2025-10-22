package com.tecsup.prj_crud_spring_boot.servicios;

import com.tecsup.prj_crud_spring_boot.modelo.entidades.Curso;

import java.util.List;

public interface CursoService {
    
    public List<Curso> listar();
    
    public void grabar(Curso curso);
    
    public Curso buscar(Integer id);
    
    public void eliminar(Integer id);
    
}
