package Oops;

class Grandparent{
	int one=1;
	void call1() {
		System.out.println("Grandparent calling the child");
	}
}
class Parent extends Grandparent{
	int two=2; 
	void call2() {
		System.out.println("Parent calling the child");
	}
}
class Child extends Parent{
	int three=3;
	void call3() {
		System.out.println("Child responding");
	}
}
public class Multilevelnheritance {

	public static void main(String[] args) {
		Child c=new Child();
		System.out.println(c.three);
		System.out.println(c.two);
		System.out.println(c.one);
		c.call1();
		c.call3();
		c.call2();
		
	}

}