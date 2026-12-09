package com.vcube.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.vcube.model.Student;
import com.vcube.utility.DBConnection;




public   class StudentDAOImple  implements StudentDaoInterface{

	
	Connection con=null;
	
	String status="fails";
	
	// This method is responsible for inserting student data into the database.

	// First, we get the database connection from DBConnection utility class.
	
//	insert--curd operation
	
//	public void insertstudent(int sid, string sname, int marks)
	public String insertstudent(Student s) 
	

	{
		
		con=DBConnection.getConnection();
		
		try {
			
//			here it comes here i did driver connection to sql
//			for inserting the data here we use preparedstatement instead of statements because of to avoid sql injection
			
		    // We use PreparedStatement instead of Statement
		    // because PreparedStatement helps prevent SQL injection
		    // when we use parameterized queries.
			
			
			PreparedStatement ps=con.prepareStatement("insert into student value(?,?,?)");
			
			
//			we connection with that preparedstatement enter query with placeholder
//			then below here we setthe values 
			
			   // Here, we pass the values from the Student object
		    // into the placeholders of the SQL query.
			  ps.setInt(1, s.getSid());
	            ps.setString(2, s.getSname());
	            ps.setInt(3, s.getMarks());
			
//	            insert right so we need every row inserted are not insert is a dml so we use executeUpdate
			int n=ps.executeUpdate();
			
			if(n>0) {
				
				status="Sucess";
			}
			
			
			 ps.close();
	            con.close();

			
			
		}
		catch(Exception e) {
			System.out.println(e);
		}
		
		return status;
		
	}


	
//	getall ---curd operation
	@Override
	public void getAllStudents() {
		
		try {
			con=DBConnection.getConnection();
			
			PreparedStatement ps=con.prepareStatement("select * from student");
			 
			ResultSet rs=ps.executeQuery();
			
			while(rs.next()) {
				System.out.println(rs.getInt(1)+":"+rs.getString(2)+":"+rs.getInt(3));
			}
			
			con.close();
			ps.close();
			rs.close();
			
		}
		catch(Exception e) {
			System.out.println(e);
			
		}
		
	}
	
//	delete---curd operation it is one step process
	
	public String deleteStudentById(int sid) {
		
		try {
			con=DBConnection.getConnection();
			
			PreparedStatement ps=con.prepareStatement("delete from student where sid=?");
			
			ps.setInt(1,sid);
			
			int n=ps.executeUpdate();
			if(n>0) {
				status="Success";
			}
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
		return status;
		
	}
	
//	update---curd operation it is two step process
//	first step is getstudentid is he is are not
	
	public String getStudentById(int sid){
		
		try {
			
			con=DBConnection.getConnection();
			
			PreparedStatement ps=con.prepareStatement("select * from student where sid=?");
			
			ps.setInt(1, sid);
			
			ResultSet rs=ps.executeQuery();
			int count=0;
			
			while(rs.next()) {
				count++;
			}
			if(count>0) {
				status="success";
			}
			
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		return status;
		
	}
	
	public String updateStudentById(int sid, Student s) {
		
		try {
			con=DBConnection.getConnection();
			
			String st=this.getStudentById(sid);
			
			if(st.equals("success")) {
				PreparedStatement ps=con.prepareStatement("update student set sname=?, marks=? where sid=?");
				
				ps.setString(1, s.getSname());
				ps.setInt(2, s.getMarks());
				ps.setInt(3, sid);
				
				int n=ps.executeUpdate();
				if(n>0) {
					status="success";
				}
			}
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
		return status;
		
	}

	

}
