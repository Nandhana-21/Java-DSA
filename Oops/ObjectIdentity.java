package Oops;
class Student{
	int id;
	String name;
}
public class ObjectIdentity {

	public static void main(String[] args) {
		Student s1=new Student();
		Student s2=new Student();
		s1.name="Nandhana";
		s1.id=203;
		s2.name="Abhishek";
		s2.id=104;
		System.out.println(s1==s2);
		

	}

}
