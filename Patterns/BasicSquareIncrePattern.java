package Patterns;


import java.util.Scanner;

public class BasicSquareIncrePattern {
	public static void main(String[] args) {
		System.out.println("Basic Square incrementing Pattern");
		Scanner sc =new Scanner(System.in);
		int n=sc.nextInt();
		int k=1;
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				System.out.print(k);
			}
			k++;
			System.out.println();
		}
		
	}
}
