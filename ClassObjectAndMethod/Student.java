package com.ClassObjectAndMethod;

public class Student {
	//contains variables, methods and constructors is optional
	//Class does not take any memory but object takes the memory. We can declare values based on the object
	//we can create public method above main method or below main method
	//datatype variable = 20; This is called initialization
	int sid; //declaring the variables
	String sname;
	String scourse;
	int sfee;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s = new Student();
		//public void MethodName1() { // - we cannot create any user defined method inside a method
			
		//}
		s.sid = 101;
		s.sname = "Manasa";
		s.scourse = "Testing";
		s.sfee = 5000;
		s.MethodName1();
		//System.out.println(sid);
				
	}
	public void MethodName1() {
		System.out.println(sid);
		System.out.println(sname);
		System.out.println(scourse);
		System.out.println(sfee);
		//Although we gave system.out.println here 
		//but Results will not be displayed as they are not called within main method
	}
	
}
