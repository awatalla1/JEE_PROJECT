package HelperClasses;

import entities.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;



public class Testhibernate {
    public static void main(String[] args) {
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

        User user = new User();
        user.setEmail("test@test.com");
        user.setPassword("1234567");
        user.setType("admin");

        session.save(user);

        tx.commit();
        session.close();
        factory.close();

        System.out.println("✅ Utilisateur inséré et table créée !");
    }
}
