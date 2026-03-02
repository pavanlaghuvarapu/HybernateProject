package com.lpu;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class Driver {
	public static void main(String[] args) {
		EntityManagerFactory emf =
			Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();//
		EntityTransaction et = em.getTransaction();//to control the only dml query
		
//		Query q = em.createQuery("select s from Student s");
//		
//		List<Student> students = q.getResultList();
//		for(Student s:students) {
//			System.out.println(s.getId()+" "+s.getName()+" "+s.getPhno());
//		}
		Query q1 = em.createQuery("select s from Student  where s.id = 8");
		
		Student  s= (Student) q1.getSingleResult();
		System.out.println(s.getId()+" "+s.getName()+" "+s.getPhno());
		

		System.out.println("Connection successful");
		System.out.println(emf);
		}
}
