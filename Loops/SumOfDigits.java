package myprjct;

public class SumOfDigits {

	public static void main(String[] args) {
		int n=1234;
		int sum=0;
		while(n>0) {
			int rem=0;
			rem=n%10;
			sum+=rem;
			n=n/10;
		}
		System.out.println(sum);
	}
}
