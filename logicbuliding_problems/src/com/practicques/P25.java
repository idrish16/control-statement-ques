package com.practicques;

import java.util.Scanner;

public class P25 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your married status [1 for married, 2 for unmarried]");
		int status = sc.nextInt();
		
		switch(status) {
		case 1:
			System.out.println("A company insures you");
			break;
		case 2:
			System.out.println("Enter your age :");
			int age = sc.nextInt();
			System.out.println("Enter your married status [1 for male, 2 for female]");
			int gender = sc.nextInt();
			
			
			 if(status == 2 && gender==1 && age >= 30 ) {
				System.out.println("A company insures you");
			}
			else if(status == 2 && gender==2 && age >= 25 ) {
				System.out.println("A company insures you");
			}
			else {
				System.out.println("A company will not2 insures you");
			}
			
		}
	
	}

}
