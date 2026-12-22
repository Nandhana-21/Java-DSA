package myprjct;

import java.util.Scanner;

public class ValidateEmailAddress {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter Email Address:");
		String email=sc.nextLine();
        if(email.matches("[a-z0-9]+@[a-z]{5}+\\.[a-z]{3}")) {
        	System.out.println("Valid Email Address");
        }
        else {
        	System.out.println("Invalid Email Address");
        }
	}

}
