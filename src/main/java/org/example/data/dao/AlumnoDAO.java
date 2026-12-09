package org.example.data.dao;

import org.example.data.model.Curso;

public interface AlumnoDAO {
    Long guardar(Curso curso);
    Long leer(Curso curso);
    Long editar(Curso curso);
    Long eliminar(Curso curso);
    Boolean persistCurso(); //Finish this man

}
