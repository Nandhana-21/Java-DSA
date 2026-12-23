package NumberSeries;
import java.util.*;
public class AdamNumber {

	public static void main(String[] args) {
		//An Adam Number is a number whose reverse's square is equal to the reverse of its original square.
		//Example: 12  12² = 144    Reverse of 12 = 21  21² = 441
        //Reverse of 144 = 441
        //So, 12 is an Adam Number.
		
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Number:");
		int n=sc.nextInt(); 
		int sqr=n*n; //square
		
		int rev=0;
		int sqr_rev=sqr; //reverse of square
		while(sqr_rev>0) {
			int digit=sqr_rev%10;
			rev=(rev*10)+digit;
			sqr_rev=sqr_rev/10; 
		}
		
		int num_rev=0;
		int temp=n; //reverse of number
		while(temp>0) {
			int digit=temp%10;
			num_rev=(num_rev*10)+digit;
			temp=temp/10;
		}
		int rev_sqr=num_rev*num_rev; 
		
		if(rev==rev_sqr)
			System.out.println("Reverse of "+sqr+" is "+rev_sqr+ " So "+n+" is Adam Number");
		else
			System.out.println("Reverse of "+sqr+" is not "+rev_sqr+ " So "+n+" is not Adam Number");
		
		
		
	}

}
