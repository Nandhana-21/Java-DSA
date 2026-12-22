package myprjct;
import java.util.*;
public class ValidateMobileno {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter mobile number:");
		String mobile=sc.nextLine();
		
		//checks all are digits and exactly 10 digits
		if(mobile.matches("[0-9]{10}")) {
			System.out.println("Valid mobile number");
		}
		else {
			System.out.println("Invalid mobile number");
		}
		

	}

}
