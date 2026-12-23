package NumberSeries;

import java.util.Scanner;

public class LucasNumberSeries {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		int n =sc.nextInt();
		int n1=2;
		int n2=1;
		for(int i=0;i<n;i++) {
			System.out.print(n1+" ");
			int n3=n1+n2;
			n1=n2;
			n2=n3;
		}

	}

}
