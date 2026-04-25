package com.java.core.datatypes;

public class Arithmetic {

	public static void main(String[] args) {
		int a = 20;
		int b = 30;
		int sum = a+b;
		
		
		float aa = 20.75f;
		float bb = 78.89f;
		float mult= aa*bb;
		
		double aaa= 789.86;
		double bbb= 897.79;
		double subt= bbb-aaa;
		
		long l = 789756l;
		int s = 895;
		long mod = l%s;
		
		System.out.println("SUMATION OF TWO INTEGER NUM :"+sum);
		System.out.println("SUBTRACTION  OF TWO DOUBLE NUM :"+subt);
		System.out.println("MOD OF ONE INT AND ONE LONG NUM :"+mod);
		System.out.println("MULTIPLICATION OF TWO FLOAT NUM :"+mult);
		System.out.println("end of the arithmetic code");
		
	}
}
