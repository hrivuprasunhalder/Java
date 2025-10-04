package exrcsepackage;
import java.util.Scanner;
public class Assignment4 {
	 public static void main(String[] Args) {
		 Scanner input=new Scanner(System.in);
		 int phonePrice=1800;
		 int numberofInstallment;
		 double installmentPerMonth;
		System.out.print("Number of installments?");
		numberofInstallment=input.nextInt();
		installmentPerMonth=(double)phonePrice/numberofInstallment;
		System.out.print("Installment per month:"+installmentPerMonth);
		
				 
	 }

}
