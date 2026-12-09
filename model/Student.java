package com.vcube.model;

public class Student {
	
//	here i create a model for when data comes from frontend to controller
//	before going to dao the data which come from frontend to controller
//	the data need to hold so for that we create model
//	here data weill set and we can get
	
	  // We create a Student model class to hold student data.
    // When data comes from the frontend to the controller,
    // we need an object to store that data.

    // So, we create a Student object and assign values
    // using setter methods.

    // Getter methods are used to retrieve those values
    // when required by other classes.
	
	private int sid;
	
	private String sname;
	private int marks;
	
	public Student() {
		
	}
	
	public Student(int sid, String sname, int marks){
		this.sid=sid;
		this.sname=sname;
		this.marks=marks;
	}
	
	
	public int getSid() {
		return sid;
	}

	public void setSid(int sid) {
		this.sid = sid;
	}

	public String getSname() {
		return sname;
	}

	public void setSname(String sname) {
		this.sname = sname;
	}

	public int getMarks() {
		return marks;
	}

	public void setMarks(int marks) {
		this.marks = marks;
	}

	
	public String toString() {
		return sid+":"+sname+":"+marks;
		
	}

}
