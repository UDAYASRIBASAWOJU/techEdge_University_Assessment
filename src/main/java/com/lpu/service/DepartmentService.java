package com.lpu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.lpu.dao.DepartmentDAO;
import com.lpu.entity.Department;
import com.lpu.entity.Student;

@Component
public class DepartmentService {
	
	@Autowired
	private DepartmentDAO departmentDAO;
	
	public Department addDpartment(int deptId, String name) {
		Department dept = new Department(deptId,name);
		
		return departmentDAO.addDepartment(dept);
	}
	
	public Department getDepartmentById(int deptId) {
		Department dept = departmentDAO.getDepartmentById(deptId);
		
		if(dept == null) {
			throw new IllegalArgumentException("Department not found");
		}
		
		return dept;
	}
	
	public void deleteDepartmentbyId(int deptId) {
		departmentDAO.deleteDepartment(deptId);
	}
	
	public void assignStudentToDepartment(int deptId, Student student) {
		departmentDAO.assignStudentToDepartment(deptId, student);
	}
	
	public List<Student> viewStudentsByDepartment(int deptId){
		return departmentDAO.viewStudentsByDepartment(deptId);
	}
}
