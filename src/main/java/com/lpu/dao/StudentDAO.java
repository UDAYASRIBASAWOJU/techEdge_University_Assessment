package com.lpu.dao;

import com.lpu.entity.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class StudentDAO {
	private EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
	
	public Student addStudent(Student student) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		et.begin();
		em.persist(student);
		et.commit();
		em.close();
		
		return student;
	}

	public Student updateStudent(int studentId, String newEmail) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Student student = em.find(Student.class, studentId);
		
		et.begin();
		if(student != null) {
			student.setEmail(newEmail);
			em.merge(student);
		}
		et.commit();
		em.close();
		
		return student;
	}
	
	public void deleteStudent(int studentId) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Student student = em.find(Student.class, studentId);
		
		et.begin();
		if(student != null) {
			em.remove(student);
		}
		et.commit();
		em.close();
	}
}
