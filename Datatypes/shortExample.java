package com.Datatypes;

public class shortExample {

	//datatype variablename
			static short shortVariable; //no need to create any object for the class if we declare it as static
		 
			public static void main(String[] args) {
				// TODO Auto-generated method stub
				System.out.println("the default value of byte variable is " +shortVariable); //displays 0
				shortVariable = 40;
				System.out.println("the default value of byte variable is " +shortVariable); 
				System.out.println("Size "+ Short.SIZE/8+" Bytes");
				System.out.println("The minimum value of byte variable is "+Short.MIN_VALUE);
				System.out.println("The minimum value of byte variable is "+Short.MAX_VALUE);

	}

}
