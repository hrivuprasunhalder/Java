package exrcsepackage;

 import java.util.Scanner;

public class Assignment9 {
	public static void main(String[]Args) {
		int option;
		Scanner input =new Scanner(System.in);
		System.out.print("Press 1/2/3 to choose English/Bangla/Hindi respectively:");
		option=input.nextInt();
		switch(option)
		{
		case 1:
			System.out.print("You selected English");
			break;
		case 2:
			System.out.print("You selected Bangla");
			break;
		case 3:
			System.out.print("You selected Hindi");
			break;
		default:
			System.out.print("Invalid input");
			break;

		
		
		
		
		}
		
		
		
		
	}

}
