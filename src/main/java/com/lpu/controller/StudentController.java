package com.lpu.controller;

import org.springframework.stereotype.Component;

import com.lpu.service.StudentService;

@Component
public class StudentController {
	private static StudentService stuService = new StudentService();
	
	public void stucallController() {
		stuService.updateStudentById(1, "iuytre234@gmail.com");
		
	}
}
