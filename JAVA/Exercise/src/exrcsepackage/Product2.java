package exrcsepackage;
import java.util.Scanner;

public class Product2 {
	public static void main(String[] Args) {
		Scanner input1=new Scanner(System.in);
		Scanner input2=new Scanner(System.in);
		int id;
		String title,price,description,category;
		System.out.println("Id:");
		id=input1.nextInt();
		System.out.println("Title:");
		title=input2.nextLine();
		System.out.println("Price:");
		price=input2.nextLine();
		System.out.println("Description:");
		description=input2.nextLine();
		System.out.println("Category:");
		category=input2.nextLine();
		System.out.println("Title:"+title);
		System.out.println("Price:"+price);
		System.out.println("Description:"+description);
		System.out.print("Category:"+category);
		
	}

}
