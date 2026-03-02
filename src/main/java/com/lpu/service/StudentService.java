package com.lpu.service;

import com.lpu.dao.StudentDAO;
import com.lpu.entity.Student;

public class StudentService {
	private StudentDAO studentDAO = new StudentDAO();

	public Student addStudent(String name, String email) {
		Student student = new Student(name, email);

		return studentDAO.addStudent(student);
	}

	public Student updateStudentById(int studentId, String newEmail) {
		Student student = studentDAO.updateStudent(studentId, newEmail);

		if (student == null) {
			throw new IllegalArgumentException("Student not found");
		}

		return student;
	}
	
	public void deleteStudentById(int studentId) {
		studentDAO.deleteStudent(studentId);
	}
}
