package org.unidirectional.oneToOne;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.unidirectional.oneToOne.Utility.HibernateUtility;
import org.unidirectional.oneToOne.entity.DocumentS;
import org.unidirectional.oneToOne.entity.Studentdata;

public class AddData {

	public static void main(String[] args) {
		//add data
		DocumentS d = new DocumentS();
		
		d.setAdharNo(153659);
		d.setPancardNo("lkj5595");
		
		Studentdata sd = new Studentdata();
		
		sd.setName("ram");
		sd.setCity("xyz");
		sd.setDoc(d);
		
		
		SessionFactory factory = HibernateUtility.getsessionFactory();
		
		Session session = factory.openSession();
		
		Transaction transaction = session.beginTransaction();
		//View all data
		
//		Query q = session.createQuery("from Studentdata");
//		
//		List<Studentdata> l = q.list();
//		
//		for(Studentdata s : l){
//		    System.out.println(s);
//		}
		
		
		
		session.persist(sd);
		
		transaction.commit();
		
		session.close();
	}
}
