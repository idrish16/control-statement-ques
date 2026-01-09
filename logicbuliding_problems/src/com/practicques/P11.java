package com.practicques;

import java.util.Scanner;

public class P11 {
	public static void main(String[] args) {
		int day;
	    System.out.println(" Enter a day :");
	    Scanner sc = new Scanner(System.in);
	    day = sc. nextInt();
	    
	    switch(day) {
	    case 1:
	    	System.out.println("Monday");
	    	break;
	    case 2:
	    	System.out.println("Tuesday");
	    	break;
	    case 3:
	    	System.out.println("Wednesday");
	    	break;
	    case 4:
	    	System.out.println("thursday");
	    	break;
	    case 5:
	    	System.out.println("Friday");
	    	break;
	    case 6:
	    	System.out.println("Saturday");
	    	break;
	    case 7:
	    	System.out.println("Sunday");
	    	break;
	    }
	}

}
