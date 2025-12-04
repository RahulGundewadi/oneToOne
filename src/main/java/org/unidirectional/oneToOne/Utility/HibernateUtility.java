package org.unidirectional.oneToOne.Utility;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;


public class HibernateUtility {

	private HibernateUtility() {
		
	}
	private static SessionFactory sessionFactory;
	
	public static SessionFactory getsessionFactory() {
		
		if(sessionFactory == null) {
			
			sessionFactory = new Configuration()
					.configure("Hibernate.cfg.xml")
					.buildSessionFactory();
		}
		return sessionFactory;
	}
}
