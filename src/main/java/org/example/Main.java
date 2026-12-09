package org.example;

import org.example.data.HibernateUtil;

public class Main {
    static void main() {
        System.out.println("" + HibernateUtil.getSessionFactory().getName());
        System.out.println();
    }
}
