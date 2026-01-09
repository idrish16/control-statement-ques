package com.practicques;

import java.util.Scanner;

public class P20 {
	   public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter Basic Salary: ");
	        double basic = sc.nextDouble();

	        double hra, da, grossSalary;

	        if (basic <= 10000) {
	            hra = basic * 0.20;
	            da = basic * 0.80;
	        } 
	        else if (basic <= 20000) {
	            hra = basic * 0.25;
	            da = basic * 0.90;
	        } 
	        else {
	            hra = basic * 0.30;
	            da = basic * 0.95;
	        }

	        grossSalary = basic + hra + da;

	        System.out.println("Basic Salary = " + basic);
	        System.out.println("HRA = " + hra);
	        System.out.println("DA = " + da);
	        System.out.println("Gross Salary = " + grossSalary);

	       
	    }

}
