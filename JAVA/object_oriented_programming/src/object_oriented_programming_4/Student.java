package object_oriented_programming_4;

public class Student {
	static int count=0;
	String name,department;
	int roll;
	Student(String n,String d,int r){
		count++;
		name=n;
		department=d;
		roll=r;
		
	}
	void displayinformation() {
		
		System.out.println("Name:"+name);
		System.out.println("Department:"+department);
		System.out.println("Roll:"+roll);
		System.out.println("Number of students:"+count);
		System.out.print("\n");
	}

}
