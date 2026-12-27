package TwoDArray;
import java.util.*;
public class IdentityMatrix {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] a = new int[n][n];
        boolean flag = true;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                a[i][j] = sc.nextInt();
            }
        }
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                if(i == j && a[i][j] != 1)
                    flag = false;

                if(i != j && a[i][j] != 0)
                    flag = false;
            }
        }
        if(flag)
            System.out.println("Identity Matrix");
        else
            System.out.println("Not Identity Matrix");

	}

}
