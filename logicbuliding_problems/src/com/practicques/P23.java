package com.practicques;

import java.util.Scanner;

public class P23 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Basic Salary: ");
        double basic = sc.nextDouble();

        double hra, da, grossSalary;

        if (basic < 1500) {
            hra = basic * 0.10;
            da = basic * 0.90;
        } else {
            hra = 500;
            da = basic * 0.98;
        }

        grossSalary = basic + hra + da;

        System.out.println("Basic Salary = " + basic);
        System.out.println("HRA = " + hra);
        System.out.println("DA = " + da);
        System.out.println("Gross Salary = " + grossSalary);

       
    }


}
