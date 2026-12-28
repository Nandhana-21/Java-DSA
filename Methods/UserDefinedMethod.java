package Methods;

public class UserDefinedMethod {
	//methods without parameters
	static void display() {
		System.out.println("Hello");
	}
	
	//methods with parameter
	static void add(int a,int b) {
		int sum=a+b;
		System.out.println(sum);
	}
    
	//methods with return type
	static int addition(int a,int b) {
		return a+b;
	}
	public static void main(String[] args) {
		display();
		add(10,20);
        int result=addition(10,20);
        System.out.println(result);
	}

}
