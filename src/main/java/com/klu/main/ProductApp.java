package com.klu.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.klu.entity.Product;

public class ProductApp {

    public static void main(String[] args) {

        Configuration conf = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory sf = conf.buildSessionFactory();
        Session session = sf.openSession();
        List<Product> products = session.createQuery(
                "from Product where price between :minPrice and :maxPrice", Product.class)
                .setParameter("minPrice", 100)
                .setParameter("maxPrice", 2000)
                .list();

        for(Product p : products){
            System.out.println(p.getName() + " " + p.getPrice());
        }
        session.close();
        sf.close();
    }
}