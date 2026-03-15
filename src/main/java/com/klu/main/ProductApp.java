package com.klu.main;

import org.hibernate.Session;

import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.klu.entity.Product;

public class ProductApp {
	public static void main(String[] args) {
		//retreving configuation object
		Configuration conf = new Configuration().configure("hibernate.cfg.xml");
		//reteving sessionfactory object
		SessionFactory sf = conf.buildSessionFactory();
		
		Product pr1 = new Product();
		Product pr2 = new Product();
		Product pr3 = new Product();
		Session s = sf.openSession();
		pr2.setName("Table");
		pr2.setDescription("From comapany ABC");
		pr2.setPrice(1500);

		pr1.setName("Chair");
		pr1.setDescription("From comapany XYZ");
		pr1.setPrice(1000);
		
		
		pr3.setName("Bench");
		pr3.setDescription("From comapany PQR");
		pr3.setPrice(2500);
		
		s.persist(pr1);
		s.persist(pr2);
		s.persist(pr3);
		Transaction tx = s.beginTransaction();
		tx.commit();
		s.close();
		
	}
}