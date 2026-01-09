package com.practicques;

import java.util.Scanner;

public class P17 {
	
	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter Cost Price (CP): ");
	        int cp = sc.nextInt();

	        System.out.print("Enter Selling Price (SP): ");
	        int sp = sc.nextInt();

	        if (sp > cp) {
	            int profit = sp - cp;
	            System.out.println("Profit = " + profit);
	        } 
	        else if (cp > sp) {
	            int loss = cp - sp;
	            System.out.println("Loss = " + loss);
	        } 
	        else {
	            System.out.println("No Profit No Loss");
	        }

	       
	    }
}



