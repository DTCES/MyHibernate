package org.example;

import org.example.data.HibernateUtil;
import org.example.data.model.Alumno;
import org.hibernate.*;

public class Util {
    public void FetchAlumno(String text){

        try (Session session = HibernateUtil.getSessionFactory().getCurrentSession()) {
            Transaction tx = session.beginTransaction();

            Alumno a = session.find(Alumno.class, 1L);   // persistente
            a.setNotaMedia(9.5);                        // solo modificamos el objeto...

            tx.commit();                                // ...y Hibernate ejecuta:
            // UPDATE alumnos SET nota_media=? WHERE id=?
        }


    }
}
