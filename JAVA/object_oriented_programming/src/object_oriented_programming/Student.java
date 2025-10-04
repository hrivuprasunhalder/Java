package object_oriented_programming;

public class Student {
	String name,department;
	int phonenumber;
	Student(String n,String d,int ph) {
		
		name=n;
		department=d;
		phonenumber=ph;
	}
	void display() {
		
		System.out.println("Name:\t"+name);
		System.out.println("Department:\t"+department);
		System.out.println("Phonenumber:\t"+phonenumber);
		System.out.println("\n");
		
	}

}
