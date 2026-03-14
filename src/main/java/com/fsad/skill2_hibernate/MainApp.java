package com.fsad.skill2_hibernate;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class MainApp {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // INSERT
        Product p1 = new Product("Laptop","Electronics",50000,5);
        Product p2 = new Product("Phone","Electronics",20000,10);

        session.save(p1);
        session.save(p2);

        tx.commit();

        // READ
        Product product = session.get(Product.class, 1);
        System.out.println("Product Name: " + product.getName());

        // UPDATE
        tx = session.beginTransaction();
        product.setPrice(45000);
        session.update(product);
        tx.commit();

        // DELETE
        tx = session.beginTransaction();
        session.delete(product);
        tx.commit();

        session.close();

        System.out.println("CRUD operations completed");

    }
}