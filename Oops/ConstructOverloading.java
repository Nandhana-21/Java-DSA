package Oops;
//creating multiple constructor using same constructor name
class students{
	int id;
	String name;
	int marks;
	students(){
		id=0;
		name="Unknown";
		marks=0;
	}
	students(int i,String n){ //constructor with parameter
		id=i;
		name=n;
	}
	
	students(int i,String n,int m){
		id=i;
		name=n;
		marks=m;
	}
	
	void display() {
		System.out.println(id+" "+name);
	}
}

public class ConstructOverloading {

	public static void main(String[] args) {
		students s1=new students(101,"Arun");
		students s2=new students(102,"Bala",50);
		students s3=new students();
		s1.display();
		s2.display();
		s3.display();

	}

}
