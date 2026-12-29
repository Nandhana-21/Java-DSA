package Oops;
//class,object,constructor all name should be same
class Students{
	int id;
	String name;
	Students(){ //constructor
		//initialize an object when it is created
		id=101;
		name="Arun";
	    }
	void display() {
		System.out.println(id);
		System.out.println(name);
	}
}
public class Constructor {
	public static void main(String[] args) {
		Students s1=new Students();
		s1.display();

	}

}
