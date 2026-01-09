package com.practicques;

import java.util.Scanner;

public class P13 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Amount");
		int amount=sc.nextInt();
		int n500=0,n200=0,n100=0,n50=0,n20=0,n10=0,n5=0,n2=0;
		if(amount>=500) {
			n500 = amount/500;
			amount = amount-n500*500;
		}
		if(amount>=200) {
			n200 = amount/200;
			amount = amount-n200*200;
		}
		if(amount>=100) {
			n100 = amount/100;
			amount = amount-n100*100;
		}
		if(amount>=50) {
			n50 = amount/50;
			amount = amount-n50*50;
		}
		if(amount>=20) {
			n20 = amount/20;
			amount = amount-n20*20;
		}
		if(amount>=10) {
			n10 = amount/10;
			amount = amount-n10*10;
		}
		if(amount>=5) {
			n5 = amount/5;
			amount = amount-n5*5;
		}
		if(amount>=2) {
			n2 = amount/2;
			amount = amount-n2*2;
		}
		
   System.out.println("Note500 = " + n500);
   System.out.println("Note200 = " + n200);
   System.out.println("Note100 = " + n100);
   System.out.println("Note50 = " + n50);
   System.out.println("Note20 = " + n20);
   System.out.println("Note10 = " + n10);
   System.out.println("Note5 = " + n5);
   System.out.println("Note2 = " + n2);
		
		
	}

}
