package Methods;

public class ParameterPassing {
	
	static void inc(int x) {
		x++;
		System.out.println(x);
	}

	public static void main(String[] args) {
		int a=10;
		inc(a); //the value of a is copied to x 
		//both the value of a and x is same.
		System.out.println(a);

	}

}
