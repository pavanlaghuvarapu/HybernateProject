package manyToone;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class fetch {
	
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Emp e = em.find(Emp.class, 1);
		
		Company company  =e.getCompany();
		System.out.println(e.getId()+" "+e.getName()+" "+e.getSal());
		
		System.out.println("Details: "+company.getCompName()+" "+company.getCompLoc());
		
		

	}
}
