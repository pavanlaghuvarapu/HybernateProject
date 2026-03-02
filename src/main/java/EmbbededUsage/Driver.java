package EmbbededUsage;

import java.util.Arrays;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Driver {
	public static void main(String[] args) {
	
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
	EntityManager em = emf.createEntityManager();
	EntityTransaction et = em.getTransaction();
	
	StudentId sid = new StudentId(9912041631L,"Pavan@gmail.com");
	StudentId sid1 = new StudentId(9912041521L,"lal@gmail.com");
	Student2 s = new Student2();
	
//	s.setId(1);
	s.setStudentid(sid);
	s.setName("Pavan");
	s.setAge(21);
	s.setSubject(Arrays.asList("java","Sql"));
	
	Address address = new Address();
	address.setCity("Piduguralla");
	address.setPincode(522413);
	address.setLandmark("opposite hanuman temple");
	
	s.setAddress(address);
	

	
	
	

	
	//for  second student
	Student2 s2 = new Student2();
//	s2.setId(1);
	s2.setStudentid(sid1);
	s2.setName("Pavan");
	s2.setAge(21);
	s2.setSubject(Arrays.asList("java","Sql"));
	

	
	s2.setAddress(address);
	

	
	et.begin();
	em.persist(s);
	em.persist(s2);
	et.commit();

	

}
}
