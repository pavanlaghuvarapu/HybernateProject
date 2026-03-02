package oneTOoneMapingCAR;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class CRUDop {
	
		EntityManagerFactory emf =
				Persistence.createEntityManagerFactory("dev");
			EntityManager em = emf.createEntityManager();//
			EntityTransaction et = em.getTransaction();
			
			
			public void save(Car c,Engine e) {
				
				et.begin();
				em.persist(c);
				em.persist(e);
				et.commit();
				
			}
			public void update() {
				Car c = em.find(Car.class, 10);
				
				c.setCarModel("TATA");
				
				et.begin();
				em.merge(c);
				et.commit();
				
				
			}
			public void delete() {
				Car c = em.find(Car.class, 10);
				Engine e = c.getEngine();
				
				et.begin();
				c.setEngine(null);
				em.remove(e);
				et.commit();
				
			}
			public void find() {
				Car c = em.find(Car.class, 10);
				
				System.out.println(c.getCarID()+" "+c.getCarModel());
				
			}
			public void findAll() {
				Query q = em.createQuery("select c from Car c");
				List<Car> li = q.getResultList();
				for(Car c:li) {
					System.out.println(c.getCarID()+" "+c.getCarModel()+" "+c.getEngine());
				}
				
			}
			public void findByModel() {
				Query q = em.createQuery("select c from Car c where c.carModel = :carModel");
				q.setParameter("carModel","SUZUKI");
				List<Car > car = q.getResultList();
				for(Car ca:car) {
					System.out.println(ca.getCarModel());
				}
			}
			
			
			public static void main(String[] args) {
				CRUDop curd = new CRUDop();
				Car c = new Car();
				Engine e = new Engine();
				e.setEngineID(1);
				e.setEngineName("suzuki");
				
				c.setCarID(10);
				c.setCarModel("TATA");
				c.setEngine(e);
				
//				curd.save(c, e);
//				curd.update();
//				curd.delete();
				curd.findByModel();
				
				
//				curd.find();
//				curd.findAll();
				
				
				

	}
}
