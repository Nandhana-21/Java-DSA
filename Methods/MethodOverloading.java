package Methods;

public class MethodOverloading {
	//same class_name same method_name but the parameters must be different
	static int add(int a,int b) {
		return a+b;
	}
	static int add(int a,int b,int c) {
		return a+b+c;
		
	}
	public static void main(String[] args) {
		//only the parameters decide which method should be called first
		System.out.println(add(10,20));
		System.out.println(add(10,20,30));


	}

}
