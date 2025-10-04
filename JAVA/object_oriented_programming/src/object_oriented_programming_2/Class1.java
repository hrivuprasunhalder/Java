package object_oriented_programming_2;

public class Class1 {
	String name,gender;
	int phonenumber;
	Class1(){
		System.out.print("No info");
	}
	Class1(String n,String g,int ph){
		name=n;
		gender=g;
		phonenumber=ph;
	}
	void displayinformation() {
		System.out.println("Name:"+name);
		System.out.println("Gender"+gender);
		System.out.println("Phone number:"+phonenumber);
		System.out.print("\n");
		
	}

}
