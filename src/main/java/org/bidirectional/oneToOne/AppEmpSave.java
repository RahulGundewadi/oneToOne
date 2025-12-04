package org.bidirectional.oneToOne;

import org.bidirectional.oneToOne.entity.Emp;
import org.bidirectional.oneToOne.entity.Pass;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.unidirectional.oneToOne.Utility.HibernateUtility;

public class AppEmpSave {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//not firstly PassSave
		
		SessionFactory factory = HibernateUtility.getsessionFactory();
		
		Session session = factory.openSession();
		
		Transaction transaction = session.beginTransaction();
		
		Pass pass = new Pass();
		pass.setPassNumber("482151");
		
		
		Emp e1 = new Emp();
		e1.setName("David");
		e1.setPass(pass);
		
		session.persist(pass);
		session.persist(e1);
		
		transaction.commit();
		
		session.close();
	}

}
