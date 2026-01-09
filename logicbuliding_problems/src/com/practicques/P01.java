package com.practicques;

import java.util.Scanner;

public class P01 {
public static void main(String[] args) {
			int a;
			int b;
			System.out.println("Enter two number for find max");
			Scanner sc = new Scanner(System.in);
			a= sc.nextInt();
			b= sc.nextInt();
			
			if(a>b) {
				System.out.println(a +" greater");
			}
			else {
				System.out.println(b +" greater");
		}
	}

}
