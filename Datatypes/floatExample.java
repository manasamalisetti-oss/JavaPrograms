package com.Datatypes;

public class floatExample {
	//datatype variablename
	static float floatVariable; //no need to create any object for the class if we declare it as static
 
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("the default value of byte variable is " +floatVariable); //displays 0
		floatVariable = 40.5f;
		System.out.println("the default value of byte variable is " +floatVariable); 
		System.out.println("Size "+ Float.SIZE/8+" Bytes");
		System.out.println("The minimum value of byte variable is "+Float.MIN_VALUE);
		System.out.println("The minimum value of byte variable is "+Float.MAX_VALUE);

	}

}
