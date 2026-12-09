package com.vcube.dao;

import com.vcube.model.Student;

public interface StudentDaoInterface {
	
	
	   // First, we create an interface.
    // Inside the interface, we declare the methods
    // that are required for database operations.

    // Then, we implement these methods in StudentDAOImple.

    // Instead of passing individual values like sid, sname and marks,
    // we pass the complete Student object.
	
//	public void insertstudent(int sid, string sname, int marks);
	
//	why i use string means data went to controller form frontend then that data went to model that
//	model-data went daoimpl and the data store at database 
//	now again the data stored the messeage should show at frotend but it stop showing at only daoimpl
//	for that propose we use string 
	public String insertstudent(Student s);
	
	public void getAllStudents();
	
	public String deleteStudentById(int sid);
	
	public String getStudentById(int sid);
	
	public String updateStudentById(int sid, Student s);
	
	

}
