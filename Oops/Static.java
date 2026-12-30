package Oops;
class student1{
	static String college="Kite";
	//if a variable or method is created as static we dont want to call it by creating a object
	//it can be directly called using the class name
	static void displayCollege() {
		System.out.println(college);
	}
}
public class Static {

	public static void main(String[] args) {
		System.out.println(student1.college);//directly called using class name
		student1.displayCollege();
	}

}
//using static method non-static variable cannot be accessed
//int rollno=101;
//static void displey(){
     //System.out.println(rollno); here it will throw error