package Oops;
//class,object,constructor all name should be same
class student{
	int id;
	String name;
	student(int i,String n){ //constructor with parameter
		id=i;
		name=n;
	    }
	void display() {
		System.out.println(id+" "+name);
	}
}

public class ParameterizedConstructor {

	public static void main(String[] args) {
		student s1=new student(101,"Arun");
		s1.display();
		student s2=new student(102,"Bala");
		s2.display();
		

	}

}
