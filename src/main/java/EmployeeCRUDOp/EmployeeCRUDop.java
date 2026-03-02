package EmployeeCRUDOp;

import java.util.List;

import com.lpu.Student;

//import com.sun.tools.javac.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class EmployeeCRUDop implements EmployeeCRUD{
	
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
	EntityManager em = emf.createEntityManager();
	EntityTransaction et = em.getTransaction();

	@Override
	public void saveEmployee(Employee e) {
		et.begin();
		em.persist(e);
		et.commit();
		System.out.println("Saved");
		
		
	}

	@Override
	public void updateEmployeeName(int id, String name) {
		Employee e= em.find(Employee.class, 12);
		
		e.setName("RavikumarOhja");
		et.begin();
		em.merge(e);
		et.commit();
		System.out.println("Updated");
		
	}

	@Override
	public void updateEmployeePhone(int id, Long phno) {
		
		Employee e = em.find(Employee.class, 12);
		e.setPhno(215155l);
		et.begin();
		em.merge(e);
		et.commit();
	}

	@Override
	public void deleteEmployee(int id) {
		Employee e = em.find(Employee.class, 12);
		
		et.begin();
		em.remove(e);
		et.commit();
		System.out.println("Deleted");
		
	}

	@Override
	public void findEmployee(int id) {
		// TODO Auto-generated method stub
		Employee e = em.find(Employee.class, 12);
		
		System.out.println(e.getId()+" "+e.getName()+" "+e.getPhno()+" "+e.getSal());
		
		
	}

	@Override
	public void finAllEmployees(Employee e) {
		// TODO Auto-generated method stub
		Query q = em.createQuery("select e from Employee e");
		List<Employee> e1 = q.getResultList();
		for(Employee em:e1) {
			System.out.println(em.getId()+" "+em.getName()+" "+em.getPhno()+" "+em.getSal());
		}
		
	}
	public static void main(String[] args) {
		EmployeeCRUDop emp = new EmployeeCRUDop();
		
		Employee e= new Employee();
		e.setId(12);
		e.setName("Ohja");
		e.setPhno(63311l);
		e.setSal(50000.0);
		
		//all calling methods
//		emp.saveEmployee(e);
//		emp.updateEmployeeName(12, "RavikumarOhja");
//		emp.updateEmployeePhone(12, 215155l);
//		emp.findEmployee(12);
//		emp.finAllEmployees(e);
		
		
	}
	
	
	

}
