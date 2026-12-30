package Oops;
//one parent multiple children
class animal{
	void eat() {
		System.out.println("Animal is eating");
	}
}
class Dog extends animal{
	void bark() {
		System.out.println("DOg is barking");
	} 
}
class Cat extends animal{
	void meow() {
		System.out.println("Cat is meowing");
	}
}
public class HierarchicalInheritance {

	public static void main(String[] args) {
		Dog d=new Dog();
		d.eat();
		d.bark(); 
		Cat c=new Cat();
		c.eat();
		c.meow();
	}

}
