package onetoManyusingBank;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Save {
	public static void main(String[] args) {
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
	EntityManager em = emf.createEntityManager();
	EntityTransaction et = em.getTransaction();
	
		
	
//		Save s = new Save();
		
		Account a1 = new Account();
		Account a2 = new Account();
		a1.setAccountId(101);
		a1.setAccountName("pavan");
		a1.setAcountLoc("HYD");
		
		a2.setAccountId(102);
		a2.setAccountName("lal");
		a2.setAcountLoc("Guntur");
		
		Bank b = new Bank();
		b.setBankId(1);
		b.setBankName("SBI");
		b.setLoc("LAWGATE");
		
		List<Account> acc = new ArrayList<Account>();
		acc.add(a1);
		acc.add(a2);
		b.setAccount(acc);
		
		et.begin();
		em.persist(b);
		em.persist(a1);
		em.persist(a2);
		et.commit();
	
	}

}


