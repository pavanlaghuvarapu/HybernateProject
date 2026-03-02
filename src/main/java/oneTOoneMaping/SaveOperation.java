package oneTOoneMaping;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class SaveOperation {
	public static void main(String[] args) {
	EntityManagerFactory emf =
			Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();//
		EntityTransaction et = em.getTransaction();
		
		Adhar a = new Adhar();
		a.setId(102);
		a.setLocation("EFG");
		
		Person p = new Person();
		p.setId(2);
		p.setName("pavan");
		p.setAdhar(a);
		
		
		
		et.begin();
		em.persist(a);
		em.persist(p);
		et.commit();
		

}
}