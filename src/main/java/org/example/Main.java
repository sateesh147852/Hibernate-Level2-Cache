package org.example;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {

        //addData();
        fetchData();
    }

    private static void fetchData() {
        SessionFactory sessionFactory = new Configuration()
                .addAnnotatedClass(Laptop.class)
                .configure()
                .buildSessionFactory();
        Session session = sessionFactory.openSession();
        Laptop laptop = session.get(Laptop.class, 100);
        System.out.println(laptop);
        Session session2 = sessionFactory.openSession();
        Laptop laptop2 = session2.get(Laptop.class, 100);
        System.out.println(laptop2);
    }


    private static void addData() {
        SessionFactory sessionFactory = new Configuration()
                .addAnnotatedClass(Laptop.class)
                .configure()
                .buildSessionFactory();

        Session session = sessionFactory.openSession();

        Laptop laptop = new Laptop();
        laptop.setId(100);
        laptop.setBrand("Apple");
        laptop.setRam(32);

        Laptop laptop2 = new Laptop();
        laptop2.setId(101);
        laptop2.setBrand("Dell");
        laptop2.setRam(16);

        Transaction transaction = session.beginTransaction();
        session.persist(laptop);
        session.persist(laptop2);
        transaction.commit();
        session.close();
    }
}