package manyToone;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Delete {
	
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Emp employee = em.find(Emp.class, 1);
//		Company com = em.find(Company.class, 101);
		
		et.begin();
		em.remove(employee);
//		em.remove(com);
		et.commit();

	}
}
