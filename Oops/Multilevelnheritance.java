package Oops;

class Grandparent{
	int one=1;
}
class Parent extends Grandparent{
	int two=2; 
}
class Child extends Parent{
	int three=3;
}
public class Multilevelnheritance {

	public static void main(String[] args) {
		Child c=new Child();
		System.out.println(c.three);
		System.out.println(c.two);
		System.out.println(c.one);
	}

}
