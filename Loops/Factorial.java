package myprjct;

import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {
		System.out.println("Factorial of a Number");
		Scanner sc =new Scanner(System.in);
		int n=sc.nextInt();
		int fac=1;
		for(int i=1;i<=n;i++) {
			fac*=i;
		}
		System.out.println(fac);
	}

}
