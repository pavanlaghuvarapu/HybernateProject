package oneTOoneMapingCAR;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Save {
	public static void main(String[] args) {
		EntityManagerFactory emf =
				Persistence.createEntityManagerFactory("dev");
			EntityManager em = emf.createEntityManager();//
			EntityTransaction et = em.getTransaction();
			
			
			
			Engine e = new Engine();
			e.setEngineID(1515);
			e.setEngineName("jncjsdc");
			
			Car c = new Car();
			c.setCarID(12);
			c.setCarModel("jvnsdj");
			c.setEngine(e);
			
			et.begin();
			em.persist(c);
			em.persist(e);
			et.commit();
			
			

	}
}
