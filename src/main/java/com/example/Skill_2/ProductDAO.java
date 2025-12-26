package com.example.Skill_2;

import java.util.List;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;

public class ProductDAO {

    private SessionFactory factory;

    public ProductDAO() {
        factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();
    }

    // INSERT
    public void saveProduct(Product p) {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        session.save(p);
        tx.commit();
        session.close();
    }

    // UPDATE
    public void updateProduct(Product p) {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        session.update(p);
        tx.commit();
        session.close();
    }

    // DELETE
    public void deleteProduct(int id) {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        Product p = session.get(Product.class, id);
        if (p != null) {
            session.delete(p);
        }
        tx.commit();
        session.close();
    }

    // READ
    public List<Product> getAllProducts() {
        Session session = factory.openSession();

        // ✅ THIS LINE IS THE MOST IMPORTANT
        List<Product> list =
                session.createQuery("FROM Product", Product.class).list();

        session.close();
        return list;
    }
}
