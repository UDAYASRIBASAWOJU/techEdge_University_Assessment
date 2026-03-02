package com.lpu.driver;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.lpu.controller.DepartmentController;
import com.lpu.controller.StudentController;

public class DeptStudentDriver {

	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(MyConfig.class);

		DepartmentController deptCont= context.getBean("departmentController", DepartmentController.class);
		StudentController stuCont = context.getBean("studentController", StudentController.class);
		
		deptCont.callController();
		//stuCont.stucallController();
	}

}
