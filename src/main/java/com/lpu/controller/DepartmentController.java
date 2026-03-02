package com.lpu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.lpu.entity.Student;
import com.lpu.service.DepartmentService;

@Component
public class DepartmentController {
	@Autowired
	private DepartmentService deptService;
	
	public void callController() {
		deptService.addDpartment(105, "Mech");
		deptService.addDpartment(109, "EEE");
	
		
		deptService.assignStudentToDepartment(105, new Student("Hery", "henry678@gmail.com"));
		deptService.assignStudentToDepartment(105, new Student("jerry", "jerryyy4@gmai.com"));
		deptService.assignStudentToDepartment(109, new Student("udaya", "udaya@gmai.com"));
		deptService.assignStudentToDepartment(109, new Student("tom", "tom234@gmai.com"));
	}

}
