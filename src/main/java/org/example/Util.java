package org.example;

import org.example.data.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.function.Function;

public interface Util {


    default <T> T enTransaccion(
            Function<Session, T> operacion) {

        try (Session session = HibernateUtil.getSessionFactory().getCurrentSession()) {

            Transaction tx = session.beginTransaction();

            try {

                T resultado = operacion.apply(session);

                tx.commit();

                return resultado;

            } catch (RuntimeException e) {

                if (tx.isActive()) {
                    tx.rollback();
                }

                throw e;
            }
        }
    }

}
