package com.practicques;

import java.util.Scanner;

public class P14 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your angle1");
		int angle1=sc.nextInt();
		System.out.println("Enter your angle2");
		int angle2=sc.nextInt();
		System.out.println("Enter your angle3");
		int angle3=sc.nextInt();
		
		int sum = angle1+angle2+angle3;
		
		if(sum == 180) {
			System.out.println("your trangle is valid");
		}
		else {
			System.out.println("your trangle is not valid");
		}
	}

}
