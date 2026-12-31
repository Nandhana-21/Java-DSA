package Oops;

class Animalss{
	void sound() {
		System.out.println("Animal makes sound");
	}
}
class dog extends Animalss{
	void sound() {
		System.out.println("Dog Barks");
	}
}
class cat extends Animalss{
	void sound() {
		System.out.println("Cat Meows");
	}

}

public class Polymorphism {

	public static void main(String[] args) {
		Animalss a;
		a=new dog();
		a.sound();
		a=new cat();
		a. sound();

	}

}
