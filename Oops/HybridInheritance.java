package Oops;
class animals{
	void eat() {
		System.out.println("Animal is eating");
	}
}
class Doggy extends animals{
	void bark() {
		System.out.println("Dog is barking");
	} 
}
class Cats extends animals{
	void meow() {
		System.out.println("Cat is meowing");
	}
}
class Puppy extends Doggy{
	void weep() {
		System.out.println("Puppy is weeping");
	}
}
public class HybridInheritance {
	public static void main(String[] args) {
		Puppy p=new Puppy();
		p.eat();
		p.bark();
		p.weep();
		Cats c=new Cats();
		c.eat();
		c.meow();
	}
}
