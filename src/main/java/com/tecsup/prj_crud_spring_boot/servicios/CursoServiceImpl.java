package com.tecsup.prj_crud_spring_boot.servicios;

import com.tecsup.prj_crud_spring_boot.modelo.daos.CursoRepository;
import com.tecsup.prj_crud_spring_boot.modelo.documents.Curso;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CursoServiceImpl implements CursoService {
    
    @Autowired
    private CursoRepository dao;
    
    @Override
    @Transactional(readOnly = false)
    public void grabar(Curso curso) {
        dao.save(curso);
    }
    
    @Override
    @Transactional(readOnly = false)
    public void eliminar(String id) {
        dao.deleteById(id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Curso buscar(String id) {
        return dao.findById(id).orElse(null);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Curso> listar() {
        return (List<Curso>) dao.findAll();
    }
}

