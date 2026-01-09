package com.practicques;

import java.util.Scanner;

public class P08 {
	public static void main(String[] args) {
		char Ch;
	    System.out.println(" Enter a Character :");
	    Scanner sc = new Scanner(System.in);
	    Ch = sc. next().charAt(0);
	   if (Ch =='a' || Ch == 'A'|| Ch =='e' || Ch == 'E' || Ch =='i' || Ch == 'I'
			  || Ch =='o' || Ch == 'O' || Ch =='u' || Ch == 'U') {
		   
		   System.out.println("alphabet is vowel");
	   }
	   else {
		   System.out.println("alpabet is consonate");
	   }
		  
	    
	    
	}

}
