package com.practicques;

import java.util.Scanner;

public class P21 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your item quantity");
		int quantity = sc.nextInt();
		System.out.println("enter your item price");
		int price = sc.nextInt();
		 if (quantity>=100) {
			 
			 int total = price * quantity; 
			 double dis = total *.10;
			 double finalprice = total - dis;
			 System.out.println("final amaunt ="+ finalprice);
			 
		 }
		 else {
			 int total = price * quantity; 
		 }
		}

}
