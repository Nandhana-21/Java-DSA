package myprjct;

import java.util.*;
public class EvenOddSum {

	public static void main(String[] args) {
		System.out.println("Sum of Even and Odd numbers");
		Scanner sc =new Scanner(System.in);
		int n=sc.nextInt();
		int odd=0;
		int even=0;
		//odd sum
		for(int i=0;i<=n;i++) {
			if(i%2!=0)
				odd+=i;
		}
		//even sum
		for(int i=0;i<=n;i++) {
			if(i%2==0)
				even+=i;
		}
		System.out.println("Odd Sum:"+odd);
		System.out.println("Even Sum:"+even);

	}

}
