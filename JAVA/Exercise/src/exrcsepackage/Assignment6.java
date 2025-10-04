package exrcsepackage;

import java.util.Scanner;

public class Assignment6 {


 public static void main(String[] Args) {
  int x;
  Scanner input=new Scanner(System.in);
  System.out.print("Type a number between 0-9");
  x=input.nextInt();
  if(x==0) {System.out.print("ZERO");}
  else if(x==1) {System.out.print("ONE");}
  else if(x==2) {System.out.print("TWO");}
  else if(x==3) {System.out.print("THREE");} 
  else if(x==4) {System.out.print("FOUR");} 
  else if(x==5) {System.out.print("FIVE");}
  else if(x==6) {System.out.print("SIX");}
  else if(x==7) {System.out.print("SEVEN");}
  else if(x==8) {System.out.print("EIGHT");}
  else if(x==9) {System.out.print("NINE");}
  else {System.out.print("Invalid parameter");}
 }
 

}