package com.chakri;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class FetchingData {

	public static void main(String[] args) {
	  
		Student s2=null;
		SessionFactory sf=new Configuration()
		                  .addAnnotatedClass(com.chakri.Student.class)
		                  .configure()
		                  .buildSessionFactory();
		//to open a session you need a session factory
		Session session=sf.openSession();
	
		s2=session.get(Student.class,134567);
	        
	        session.close();
	        sf.close();
		System.out.println(s2);

	}

}
