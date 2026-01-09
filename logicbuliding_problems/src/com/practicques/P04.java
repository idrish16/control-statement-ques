package com.practicques;

import java.util.Scanner;

public class P04 {
	public static void main(String[] args) {
		
	
    int num;
    System.out.println(" Enter a number :");
    Scanner sc = new Scanner(System.in);
    num = sc. nextInt();
  
	        if (num %5 ==0) {
	            System.out.println("Number is divided by 5");
	        }
	        if( num % 11 ==0) {
	            System.out.println("Number is divided by 11");
	        }
	        else {
	        	 System.out.println("Number isnot  divided by 5 and 11");
	        	
	        }

	        
	    }

}
