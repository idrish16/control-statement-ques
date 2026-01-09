package com.practicques;

import java.util.Scanner;

public class P22 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your joining year");
		int joinyear = sc.nextInt();
		System.out.println("enter your current year");
		int currentyear = sc.nextInt();
		if(currentyear - joinyear > 3) {
			System.out.println("you have given Rs = 2500 bonus");
		}
		else
		{
			System.out.println("you havenot given any bonus");
		}
		
		
	}
}
