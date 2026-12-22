package org.example;

import org.example.data.HibernateUtil;

import static org.example.Test.probarBloqueoOptimista;

public class Main {
    static void main() {
        System.out.println("" + HibernateUtil.getSessionFactory().getName());
        probarBloqueoOptimista(1L);
    }
}
