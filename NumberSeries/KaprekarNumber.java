package NumberSeries;
import java.util.*;


public class KaprekarNumber {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Number:");
		int n=sc.nextInt();
		int count=0;
		int temp=n;
		while(temp>0) {  //count number of digits to split the square
			count++;
			temp=temp/10;
		}
		int sqr=n*n;
    	System.out.println(sqr);
    	int div=(int)Math.pow(10,count);
    	int right = sqr % div;
    	int left = sqr / div;
    	int sum=left+right;
    	System.out.println("Sum of "+left+" and "+right+" is "+sum);
	    if(sum==n)
	    	System.out.println(n+" is a Kapreka Number");
	    else
	    	System.out.println(n+" not is a Kapreka Number");
	}
}
