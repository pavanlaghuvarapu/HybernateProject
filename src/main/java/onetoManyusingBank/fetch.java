package onetoManyusingBank;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class fetch {
	
	public static void main(String[] args) {
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
	EntityManager em = emf.createEntityManager();
	EntityTransaction et = em.getTransaction();
	
	Bank b = em.find(Bank.class, 1);
	
	System.out.println(b.getBankId()+" "+b.getBankName()+" "+b.getLoc());
	
	List<Account> acc = b.getAccount();
	for(Account a:acc) {
		System.out.println(a.getAccountId()+" "+a.getAccountName()+" "+a.getAcountLoc());
	}
	 
	

	}
}
