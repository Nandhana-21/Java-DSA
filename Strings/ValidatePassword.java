package myprjct;
import java.util.*;

public class ValidatePassword {

	public static void main(String[] args) {
	//Check whether a password contains uppercase, lowercase, number and special character.
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter Email Address:");
		String pass=sc.nextLine();
		if(pass.matches("[?=.*A-Z]?=.*[a-z0-9][.@#%]{1}{8,}")) {
			System.out.println("Valid Password ");
		}//{8,} represents minimum 8 character
		//?=.* atleast one uppercase letter
		else {
			System.out.println("Invalid Password");
		}
	}

}
