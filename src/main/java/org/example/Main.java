
package org.example;

import org.example.data.HibernateUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println(
                HibernateUtil.getSessionFactory().getName()
        );

        System.out.println("¿Qué alumno desea matricular? (Id)");

        Long alumnoId = teclado.nextLong();

        teclado.nextLine();

        System.out.println(
                "¿De qué asignaturas desea matricularle? (Id, Id, ...)"
        );

        String entrada = teclado.nextLine();

        List<Long> asignaturas = new ArrayList<>();

        // Convertimos los IDs introducidos en una lista
        String[] ids = entrada.split(",");

        for (String id : ids) {
            asignaturas.add(Long.parseLong(id.trim()));
        }

        // Llamamos al método matricular
        Util util = new Util();

        util.matricular(alumnoId, asignaturas);

        teclado.close();
    }
}
