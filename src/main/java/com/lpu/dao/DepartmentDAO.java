package com.lpu.dao;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.lpu.entity.Department;
import com.lpu.entity.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;

@Component
public class DepartmentDAO {
	@Autowired
	private EntityManagerFactory emf;

	public Department addDepartment(Department dept) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();

		et.begin();
		em.persist(dept);
		et.commit();
		em.close();
		
		return dept;
	}

	public Department getDepartmentById(int deptId) {
		EntityManager em = emf.createEntityManager();
		
		Department dept = em.find(Department.class, deptId);
		
		em.close();
		
		return dept;
	}

	public void deleteDepartment(int deptId) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Department dept = em.find(Department.class, deptId);
		
		et.begin();
		if(dept != null) {
			em.remove(dept);
		}
		et.commit();
		em.close();
	}

	public void assignStudentToDepartment(int deptId, Student student) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Department dept = em.find(Department.class, deptId);
		if (dept == null) 
			return;
		student.setDept(dept);
		
		dept.getStudents().add(student);
		
		et.begin();
		student.setDept(dept);         
	    dept.getStudents().add(student);
		em.persist(student);
		et.commit();
		em.close(); 
	}

	public List<Student> viewStudentsByDepartment(int deptId) {
		EntityManager em = emf.createEntityManager();
		
		Department dept = em.find(Department.class, deptId);
		
		return dept.getStudents();
	}
}
