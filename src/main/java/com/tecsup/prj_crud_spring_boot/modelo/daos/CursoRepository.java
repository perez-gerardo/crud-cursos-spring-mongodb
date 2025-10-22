package com.tecsup.prj_crud_spring_boot.modelo.daos;

import com.tecsup.prj_crud_spring_boot.modelo.entidades.Curso;
import org.springframework.data.repository.CrudRepository;

public interface CursoRepository extends CrudRepository<Curso, Integer> {
    
}
