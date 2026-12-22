package org.example;

import jakarta.persistence.OptimisticLockException;
import org.example.data.HibernateUtil;
import org.example.data.model.Asignatura;
import org.hibernate.Session;
import org.hibernate.StaleObjectStateException;
import org.hibernate.Transaction;

public class Test {
    public static void probarBloqueoOptimista(Long id) {

        try (Session sessionA = HibernateUtil.getSessionFactory().openSession();
             Session sessionB = HibernateUtil.getSessionFactory().openSession()) {

            Transaction txA = sessionA.beginTransaction();
            Transaction txB = sessionB.beginTransaction();

            try {

                // Ambos leen la misma versión
                Asignatura a =
                        sessionA.find(Asignatura.class, id);

                Asignatura b =
                        sessionB.find(Asignatura.class, id);

                System.out.println(
                        "Versión A: " + a.getVersion()
                );

                System.out.println(
                        "Versión B: " + b.getVersion()
                );

                // Usuario A modifica
                a.setPlazasLibres(
                        a.getPlazasLibres() - 1
                );

                sessionA.flush();

                txA.commit();

                System.out.println(
                        "Usuario A: actualización correcta"
                );

                // Usuario B modifica su copia antigua
                b.setPlazasLibres(
                        b.getPlazasLibres() - 1
                );

                sessionB.flush();

                txB.commit();

            } catch (RuntimeException e) {

                if (txA.isActive()) {
                    txA.rollback();
                }

                if (txB.isActive()) {
                    txB.rollback();
                }

                if (e instanceof OptimisticLockException
                        || e instanceof StaleObjectStateException
                ) {
                    System.out.println(
                            "Conflicto de concurrencia detectado"
                    );
                } else {
                    throw e;
                }
            }
        }
    }

}
