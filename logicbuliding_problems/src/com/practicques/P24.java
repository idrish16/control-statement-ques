package com.practicques;

import java.util.Scanner;

public class P24 {
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int total = 0;

        System.out.print("Enter marks of Subject 1: ");
        total += sc.nextInt();

        System.out.print("Enter marks of Subject 2: ");
        total += sc.nextInt();

        System.out.print("Enter marks of Subject 3: ");
        total += sc.nextInt();

        System.out.print("Enter marks of Subject 4: ");
        total += sc.nextInt();

        System.out.print("Enter marks of Subject 5: ");
        total += sc.nextInt();

        double percentage = total / 5.0;

        System.out.println("Total Marks = " + total);
        System.out.println("Percentage = " + percentage + "%");

        if (percentage >= 60) {
            System.out.println("Division: First Division");
        }
        else if (percentage >= 50) {
            System.out.println("Division: Second Division");
        }
        else if (percentage >= 40) {
            System.out.println("Division: Third Division");
        }
        else {
            System.out.println("Division: Fail");
        }
	}

}
