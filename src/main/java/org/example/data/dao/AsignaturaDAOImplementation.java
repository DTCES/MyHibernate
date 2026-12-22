package org.example.data.dao;


import org.example.data.model.Asignatura;

public class AsignaturaDAOImplementation implements AsignaturaDAO {

    public void reservarPlaza(Long asignaturaId) {

        enTransaccion(session -> {

            Asignatura asignatura =
                    session.find(Asignatura.class, asignaturaId);

            if (asignatura == null) {
                throw new IllegalArgumentException(
                        "Asignatura no encontrada"
                );
            }

            if (asignatura.getPlazasLibres() <= 0) {
                throw new IllegalStateException(
                        "No quedan plazas libres"
                );
            }

            asignatura.setPlazasLibres(
                    asignatura.getPlazasLibres() - 1
            );

            return null;
        });
    }


}
