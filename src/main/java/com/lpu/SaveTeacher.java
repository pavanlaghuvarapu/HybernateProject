package com.lpu;

import java.lang.annotation.ElementType;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class SaveTeacher {
	
	public static void main(String[] args) {
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Teacher t2 = new Teacher();
		t2.setId(7);
		t2.setName("Pavankumar");
		t2.setPhone(99120);
		
		Teacher t3 = new Teacher();
		t3.setId(8);
		t3.setName("lalsri");
		t3.setPhone(78963);
		
		et.begin();
		em.persist(t2);//methods call
		em.persist(t3);
		et.commit();
		
		
	}

}
