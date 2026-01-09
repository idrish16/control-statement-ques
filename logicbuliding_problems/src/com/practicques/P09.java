package com.practicques;

import java.util.Scanner;

public class P09 {
	public static void main(String[] args) {
		char Ch;
	    System.out.println(" Enter a Character :");
	    Scanner sc = new Scanner(System.in);
	    Ch = sc. next().charAt(0);
	    
            if (Ch >='A'  && Ch <='Z' || Ch >= 'a' && Ch <='z') {
	    	
	    	     System.out.println("character is alphabet");
	        }
            else if(Ch >= '0')
            {
            	 System.out.println("character is digit");
            	
            }
            else {
            	 System.out.println("character is special character");
            }
	}


}
