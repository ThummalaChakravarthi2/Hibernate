package com.chakri;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {

	public static void main(String[] args) {
	  
		Student s1=new Student();
		s1.setAge(24);
		s1.setName("ammulu");
		s1.setRollno(13456769);
		Configuration cfg=new Configuration();
		cfg.addAnnotatedClass(com.chakri.Student.class);
		cfg.configure();
		SessionFactory sf=cfg.buildSessionFactory();
		//to open a session you need a session factory
		Session session=sf.openSession();
		Transaction transaction=session.beginTransaction();
		
	        session.persist(s1);   // <-- use persist instead of save
	        transaction.commit();
	        session.close();
	        sf.close();
		System.out.println(s1);

	}

}
