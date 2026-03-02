package com.lpu.entity;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Department {
	@Id
	private int deptId;
	
	private String name;
	
	@Autowired
	@OneToMany(mappedBy = "dept", cascade = CascadeType.PERSIST)
	private List<Student> students;
	
	
	public Department() {

	}

	public Department(int deptId, String name) {
		this.deptId = deptId;
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<Student> getStudents() {
		return students;
	}

	public void setStudents(List<Student> students) {
		this.students = students;
	}
}
