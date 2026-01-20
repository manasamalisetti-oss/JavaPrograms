package com.Datatypes;

public class IntExample {

	//datatype variablename
		static int intVariable; //no need to create any object for the class if we declare it as static
	 
		public static void main(String[] args) {
			// TODO Auto-generated method stub
			System.out.println("the default value of byte variable is " +intVariable); //displays 0
			intVariable = 40;
			System.out.println("the default value of byte variable is " +intVariable); 
			System.out.println("Size "+ Integer.SIZE/8+" Bytes");
			System.out.println("The minimum value of byte variable is "+Integer.MIN_VALUE);
			System.out.println("The minimum value of byte variable is "+Integer.MAX_VALUE);
}
}