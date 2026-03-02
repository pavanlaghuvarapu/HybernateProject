package oneTOoneMaping;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class DeleteOperation {
	public static void main(String[] args) {
		EntityManagerFactory emf =
				Persistence.createEntityManagerFactory("dev");
			EntityManager em = emf.createEntityManager();//
			EntityTransaction et = em.getTransaction();
			
			Person p = em.find(Person.class, 2);
			
			Adhar a= p.getAdhar();			
			et.begin();
			p.setAdhar(null);
			em.remove(a);
			et.commit();
			System.out.print("yes");

}
}
