package com.tecsup.prj_crud_spring_boot.modelo.daos;

import com.tecsup.prj_crud_spring_boot.modelo.entidades.Alumno;
import org.springframework.data.repository.CrudRepository;

public interface AlumnoRepository extends CrudRepository<Alumno, Integer> {
    
}
