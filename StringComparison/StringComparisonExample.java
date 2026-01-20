package com.StringComparison;

public class StringComparisonExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1 = "Livetech";
		System.out.println(s1);
		
		String s2 = "Livetech123@gmail.com";
		System.out.println(s2);
		
		System.out.println(s1+s2);
		
		String s3="Hello";
		String s4 = new String("Hello");

		String s5="Hello";
		String s6 = new String("Hello");
		
		System.out.println(s3==s5);//true
		System.out.println(s4==s5);//false
		System.out.println(s4==s6);//false
		System.out.println(s5==s6);//false
		
		//equals()
		System.out.println(s3.equals(s5));//true
		System.out.println(s3.equals(s4));//true
		System.out.println(s4.equals(s6));//true
		System.out.println(s5.equals(s6));//true
		
		String s7 = "Hello World";
		String s8 = "HELLO WORLD";
		
		System.out.println(s7.equals(s8));//false
		
		//equalsIgnoreCare
		System.out.println(s7.equalsIgnoreCase(s8));//true
		
		//contains()
		System.out.println(s7.contains("e")); //true
		System.out.println(s7.contains("y")); //false
		System.out.println(s7.contains("W")); //true
		System.out.println(s8.contains("e")); //false
		System.out.println(s7.contains("w")); //false
		
		//startsWith
		System.out.println("startsWith");
		System.out.println(s1.startsWith("L"));//true
		System.out.println(s1.startsWith("l"));//false
		System.out.println(s8.startsWith("HE"));//true
		System.out.println(s1.startsWith("he"));//false
		
		//endsWith
		System.out.println("endsWith");
		System.out.println(s1.endsWith("u"));//false
		System.out.println(s1.endsWith("h"));//true
		System.out.println(s8.endsWith("q"));//false
		System.out.println(s8.endsWith("D"));//true
		
		//length
		System.out.println("length");
		System.out.println(s1.length());//8
		System.out.println(s2.length());//21
		
		//trim
		
	}

}
