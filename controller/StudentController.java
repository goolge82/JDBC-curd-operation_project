package com.vcube.controller;

import com.vcube.dao.StudentDAOImple;
import com.vcube.model.Student;

public class StudentController {
	
//	here controller take as main method 

	public static void main(String[] args) {
		
		StudentDAOImple sd=new StudentDAOImple();
		
		   // Main method is the starting point of this application.
		

        // Creating DAO object to access database operations.

		 // Creating Student model object to hold student details.
		
		  // Assigning student details using setter methods. 	
		
		Student s=new Student();
		
		
		
		   // Passing the Student object to the DAO method
        // to insert the data into the database.
		
		s.setSid(1);
		s.setSname("Chittem Charan");
		s.setMarks(100);
//		String status=sd.insertstudent(s);
//		if(status.equals(status)){
//			System.out.println("row inserted successfully");
//		}
//		else {
//			System.out.println("something went wrong");
//		}
		
//		sd.deleteStudentById(4);
		
		sd.updateStudentById(1, s);
		sd.getAllStudents();
		
//		sd.insertstudent(101,"charan,10);
		

	}

}
