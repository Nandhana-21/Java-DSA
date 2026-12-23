package NumberSeries;

import java.util.Scanner;

public class StrongNumber {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		int n=sc.nextInt();
		int num=n;
		int sum=0;
		while(n>0) {
			int digit=n%10;
			int j=1;
			for(int i=1;i<=digit;i++) {
				j=j*i; 
			}
			sum=sum+j;
			n=n/10;
		}
		if(num==sum) {
			System.out.println(num+" is Strong Number");
		}
		else {
			System.out.println(num+" is not Strong Number");
		}
			
	}

}
