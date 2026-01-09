package com.practicques;

import java.util.Scanner;

public class P10 {
	public static void main(String[] args) {
		char Ch;
	    System.out.println(" Enter a Character :");
	    Scanner sc = new Scanner(System.in);
	    Ch = sc. next().charAt(0);
	    
            if (Ch >='A'  && Ch <='Z') {
	    	
	    	     System.out.println("alphabet is in Uppercase");
	        }
            else if(Ch >='a'  && Ch <='z')
            {
            	System.out.println("alphabet is in Lowercase");
            }
            else {
            	System.out.println("Plzzz Enter only alphabets");
            }
	}

}
