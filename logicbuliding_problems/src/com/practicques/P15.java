package com.practicques;

import java.util.Scanner;

public class P15 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your side1");
		int side1=sc.nextInt();
		System.out.println("Enter your side2");
		int side2=sc.nextInt();
		System.out.println("Enter your side3");
		int side3=sc.nextInt();
		
		
		if(side1 +side2 > side3 || side2 + side3 > side1||side3+side1>side2) {
			System.out.println("your trainge is valid");
			
		}
		else {
			System.out.println("your traingle is not valid");
		}
	
	}

}
