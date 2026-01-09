package com.practicques;

import java.util.Scanner;

public class P02 {
	public static void main(String[] args) {
		System.out.println("Enter your three number for find max");
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		int n1 = sc.nextInt();
		int n2 = sc.nextInt();
		
		if(n >n1 && n > n2) {
			System.out.println(n +" is gretest number ");
		}
		else if(n1 > n && n1 > n2) {
			System.out.println(n1 +" is gretest number ");
				
		}
		else {
			System.out.println(n2 +" is gretest number ");
		}
	}

}
