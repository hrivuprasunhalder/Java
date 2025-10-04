package exrcsepackage;

import java.util.Scanner;

public class Assignment8 {
	public static void main(String[]args) {
		char x,y;
		Scanner input=new Scanner(System.in);
		System.out.print("Have you done your master's?y/n");
		x=input.next().charAt(0);
		System.out.print("Are you fluent in English? y/n");
		y=input.next().charAt(0);
		if(x=='y'&&y=='y') {System.out.print("You are eligible for the job"   );}
		else {System.out.print("You are not eligible for the job");}
	
		
		
		
		
		
	}

}
