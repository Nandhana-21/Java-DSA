package myprjct;

public class loop_practice {

	public static void main(String[] args) {
		//print 1-50 for loop
		for(int i=1;i<50;i++) {
			System.out.println(i);
		}
		
		//print odd and even numbers from 1 to n
		int n=10;
		System.out.print("Odd Number:");
		for(int i=1;i<=n;i++) {
			if(i%2!=0)
				System.out.print(i+" ");	
		}
		System.out.println();
		System.out.print("Even Number:");
		for(int i=1;i<=n;i++) {
			if(i%2==0)
				System.out.print(i+" ");	
		}
		System.out.println();
        
		//multiplication table of 5
		int num=5;
		for(int i=1;i<=10;i++) {
			System.out.println(i+"*"+num+"="+i*num);
		}
		
		
	}

}


