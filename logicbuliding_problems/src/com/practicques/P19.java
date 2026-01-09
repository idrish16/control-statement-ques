package com.practicques;

import java.util.Scanner;

public class P19 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter electricity units consumed: ");
        int units = sc.nextInt();

        double bill = 0;

        if (units <= 50) {
            bill = units * 0.50;
        } 
        else if (units <= 150) {
            bill = units *0.75;
        } 
        else if (units <= 250) {
        	 bill = units *1.20;
        } 
        else {
            bill = units * 1.50;
                 
        }

        // Add 20% surcharge
        double surcharge = bill * 0.20;
        double totalBill = bill + surcharge;

        System.out.println("Electricity Bill (without surcharge): ₹" + bill);
        System.out.println("Surcharge (20%): ₹" + surcharge);
        System.out.println("Total Electricity Bill: ₹" + totalBill);
    }

}
