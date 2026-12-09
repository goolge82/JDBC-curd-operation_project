package com.vcube.utility;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	
	
//	whereas dbconnection here createing propuse is insed of writing for evey method need to connect database 
//	here by creating utility package in that dbconnection class we can use future also and any where
	
    // We create a separate DBConnection utility class
    // to avoid writing database connection code repeatedly
    // in every DAO method.

    // By creating a reusable getConnection() method,
    // we can establish a database connection whenever required.
	
	static Connection con=null;
	
	public static  Connection getConnection() {
		
		try {
			
            Class.forName("com.mysql.cj.jdbc.Driver");
			
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/b77","root","root");
			
			
		}
		catch(Exception e) {
			
			System.out.println(e);
			
		}
		return con;

		
	}

}
