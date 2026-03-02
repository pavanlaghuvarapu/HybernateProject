package com.lpu;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class findTeacherId {
	public static void main(String[] args) {
	
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
	EntityManager em = emf.createEntityManager();
	
	Teacher teach = em.find(Teacher.class, 6);
	
	
	System.out.println(teach.getId());
	System.out.println(teach.getName());
	System.out.println(teach.getPhone());
	
	}
	

}
