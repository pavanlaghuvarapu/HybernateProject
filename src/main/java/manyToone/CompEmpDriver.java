package manyToone;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class CompEmpDriver {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Company company = new Company();
		
		company.setCompId(101);
		company.setCompName("CAP");
		company.setCompLoc("Banglore");
		
		Emp employee = new Emp();
		employee.setId(1);
		employee.setName("pavan");
		employee.setSal(50000.0);
		employee.setCompany(company);
		
		Emp employee1 = new Emp();
		employee1.setId(2);
		employee1.setName("kumar");
		employee1.setSal(500000.0);
		employee1.setCompany(company);
		
		et.begin();
		em.persist(employee);
		em.persist(employee1);
		em.persist(company);
		et.commit();
		
		
		

	}
}
