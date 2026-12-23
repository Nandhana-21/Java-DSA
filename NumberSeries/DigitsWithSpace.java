package NumberSeries;
import java.util.*;
public class DigitsWithSpace {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int num=0;
		while(n>0) {
			int digit=n%10;
			num=num*10+digit;
			n=n/10;
		} 
		while(num>0) {
			int digit=num%10;
			System.out.print(digit+" ");
			num=num/10;
		}
		

	}

}
