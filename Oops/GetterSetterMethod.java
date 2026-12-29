package Oops;

//Setter Method (set) – Used to assign or update a value.
//Getter Method (get) – Used to retrieve or access a value.
class stud{
	private int age; //this.age
	public void setAge(int a) { //a
		//this is a keyword and it refers to the current object
		this.age=a; 
		//this.age - class's instant  variable
		//a - methods's local parameter
	}
	
	public int getAge() {
		return age;
	}
}
public class GetterSetterMethod {

	public static void main(String[] args) {
		stud s=new stud();
		s.setAge(22);
		System.out.println(s.getAge());
	}

}
