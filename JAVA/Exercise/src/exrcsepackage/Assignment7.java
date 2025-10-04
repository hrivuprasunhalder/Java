package exrcsepackage;

import java.util.Scanner;

public class Assignment7 {
	public static void main(String[] Args) {
		
	char ch;
	System.out.print("Do you like JAVA?\nt");
	Scanner input=new Scanner(System.in);
	ch=input.next().charAt(0);
	if(ch=='Y'||ch=='y') {System.out.print("You like JAVA");}
	else if(ch=='N'||ch=='n') {System.out.print("You don't like JAVA");}
	else {System.out.print("Invalid parameter");}
	
	
		
		
		
		
		
	}

}
