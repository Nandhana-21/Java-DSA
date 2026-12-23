package NumberSeries;
import java.util.Scanner;

public class HarshadNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int num=n;
		int sum=0;
		while(n>0) {
			int digit=n%10;
			sum=sum+digit;
			n=n/10;
		}
		if(num%sum==0)
			System.out.println(num+" Harshad Number");
		else
			System.out.println(num+" not Harshad Number");
	}

}
