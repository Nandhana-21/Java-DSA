package Patterns;

public class SquaredNumberStarPattern {

	public static void main(String[] args) {
		int n=4;
		int num=1;
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				if(i==0 || i==n-1) {
					if(j==n-1) {
						System.out.print(num);
						num++;
					}else {
						System.out.print(num+"*");
						num++;
					}
				}
				else if(i%2!=0) {
					if(j==n-1) {
						System.out.print(num+4);
						num++;
					}else {
						System.out.print((num+4)+"*");
						num++;
					}
				}
				else {
					if(j==n-1) {
						System.out.print(num-4);
						num++;
					}else {
						System.out.print((num-4)+"*");
						num++;
					}
				}
				
				
			}
			System.out.println();
		}

	}

}
