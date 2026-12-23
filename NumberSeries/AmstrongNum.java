package NumberSeries;

public class AmstrongNum {

	public static void main(String[] args) {
		int n=153;
		int temp=n;
		int count=0;
		while(temp>0) {
			count++;
			temp=temp/10;
		}
		temp=n;
		int sum=0;
		while(temp>0) {
			int rem=0;
			rem=temp%10;
			sum+=(int)Math.pow(rem, count);
			temp=temp/10;
		}
		
		if(sum==n)
			System.out.println("Amstrong Number");
		else
			System.out.println("Not Amstrong Number");

	}

}
