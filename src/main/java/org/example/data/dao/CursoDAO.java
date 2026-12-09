package org.example.data.dao;

import org.example.data.model.Alumno;

public interface CursoDAO {

    Long guardar(Alumno alumno);
    Long leer(Alumno alumno);
    Long editar(Alumno alumno);
    Long eliminar(Alumno alumno);
    Boolean persistAlumno(); //Do this man



}
