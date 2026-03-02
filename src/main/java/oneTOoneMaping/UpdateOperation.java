package oneTOoneMaping;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class UpdateOperation {
	public static void main(String[] args) {
		EntityManagerFactory emf =
				Persistence.createEntityManagerFactory("dev");
			EntityManager em = emf.createEntityManager();//
			EntityTransaction et = em.getTransaction();
			
			Person p = em.find(Person.class, 2);
//			p.setName("pavan121");
//			
//			et.begin();
//			em.merge(p);
//			et.commit();

	}
}
