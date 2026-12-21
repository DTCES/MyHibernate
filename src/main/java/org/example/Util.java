package org.example;

import org.example.data.HibernateUtil;
import org.example.data.model.Alumno;
import org.example.data.model.Asignatura;
import org.hibernate.*;

import java.util.List;

public class Util {
    public void FetchAlumno(String text) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            Alumno a = session.find(Alumno.class, 1L);   // persistente
            a.setNotaMedia(9.5);                        // solo modificamos el objeto...
            tx.commit();                                // ...y Hibernate ejecuta:
            // UPDATE alumnos SET nota_media=? WHERE id=?
        }
    }

    public void matricular(Long alumnoId, List<Long> asignaturas) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            // Buscamos al alumno
            Alumno alumno = session.find(Alumno.class, alumnoId);

            if (alumno == null) {
                throw new RuntimeException("El alumno no existe");
            }

            // Comprobamos todas las asignaturas antes de matricular
            for (Long asignaturaId : asignaturas) {

                Asignatura asignatura =
                        session.find(Asignatura.class, asignaturaId);

                if (asignatura == null) {
                    throw new RuntimeException(
                            "La asignatura " + asignaturaId + " no existe"
                    );
                }

                // Comprobamos las plazas libres
                if (asignatura.getPlazasLibres() <= 0) {
                    throw new RuntimeException(
                            "No hay plazas libres en la asignatura "
                                    + asignaturaId
                    );
                }
            }

            // Si todo bien, matriculamos al alumno
            for (Long asignaturaId : asignaturas) {

                Asignatura asignatura =
                        session.find(Asignatura.class, asignaturaId);

                alumno.getAsignaturas().add(asignatura);

                // Restamos una plaza
                asignatura.setPlazasLibres();
            }


            tx.commit();

            System.out.println("Matriculación realizada correctamente.");

        } catch (Exception e) {

            if (tx != null && tx.isActive()) {
                tx.rollback();
            }

            System.out.println("Error al matricular: " + e.getMessage());
        }
    }
}
