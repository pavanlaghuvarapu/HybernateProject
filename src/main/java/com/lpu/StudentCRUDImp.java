package com.lpu;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class StudentCRUDImp  implements StudentCRUD{
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
	EntityManager em = emf.createEntityManager();
	EntityTransaction et = em.getTransaction();

	@Override
	public void saveStudent(Student s1) {
		et.begin();
		em.persist(s1);
		et.commit();
		System.out.println("Saved");
		
		
		
	}

	@Override
	public void updateStudentName(int id, String name) {
		
		Student s1 = em.find(Student.class, 11);
		s1.setName("ndkjvnjd");
		et.begin();
		em.merge(s1);
		et.commit();
		
	}

	@Override
	public void updateStudentPhone(int id, int phno) {
		Student s1 = em.find(Student.class, 11);
		
		s1.setPhno(6262);
		et.begin();
		em.merge(s1);
		et.commit();
		
		
	}

	@Override
	public void deleteStudent(int id) {
		Student s = em.find(Student.class, 11);
		et.begin();
		em.remove(s);
		et.commit();
		
		System.out.println("removed");
		
		
	}

	@Override
	public void findStudent(int id) {
		
		Student s1 = em.find(Student.class, 12);
		
		System.out.println(s1.getId());
		System.out.println(s1.getName());
		System.out.println(s1.getPhno());
		
		
	}
	@Override
	public void finAllStudent(Student s) {
		Query q = em.createQuery("select s1 from Student s");
		List<Student> stu = q.getResultList();
		for(Student s1:stu) {
		System.out.println(s1.getId()+" "+s1.getName()+" "+s1.getPhno());
		}
		
	}
	
	public static void main(String[] args) {
		StudentCRUDImp st = new StudentCRUDImp();
		
		Student s1 = new Student();
		s1.setId(13);
		s1.setName("lalal");
		s1.setPhno(845);
		
//		st.saveStudent(s1);
//		st.updateStudentName(11, "ndkjvnjd");
//		st.updateStudentPhone(11, 6262);
//		st.deleteStudent(12);
//		st.findStudent(12);
//		Object o ;
		st.finAllStudent(s1);
		
 		
		
	
	}

	
	
	

}
