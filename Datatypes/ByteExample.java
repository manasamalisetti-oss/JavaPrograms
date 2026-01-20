package com.Datatypes;

public class ByteExample {
	//datatype variablename
	static byte byteVariable; //no need to create any object for the class if we declare it as static
	static Byte byteVariable1; 
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("the default value of byte variable is " +byteVariable); //displays 0
		System.out.println("the default value of byte variable is " +byteVariable1); //displays null because of Byte
		byteVariable = 40;
		System.out.println("the default value of byte variable is " +byteVariable); 
		System.out.println("Size "+ Byte.SIZE/8+" Bytes");
		//System.out.println("Size "+ byte.SIZE/8+" Bytes");
		System.out.println("The minimum value of byte variable is "+Byte.MIN_VALUE);
		System.out.println("The minimum value of byte variable is "+Byte.MAX_VALUE);
	}

}
