package myprjct;

import java.util.Scanner;

public class SumOfFactorial {

	public static void main(String[] args) {
		// Input: n = 3, Numbers: 2 3 4 → Output: 2! + 3! + 4! = 32
		System.out.println("Sum of number's factorial");
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int sum=0;
		for(int i=1;i<=n;i++) {
			int num =sc.nextInt();
			int fac=1;
			for(int j=1;j<=num;j++) {
				fac*=j;
			}
			sum+=fac;
		}
		System.out.println(sum);
		

	}

}
