package TwoDArray;
import java.util.*;

class DiagonalMatrix {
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
                if(i != j && a[i][j] != 0)
                    flag = false;
            }
        }
        if(flag)
            System.out.println("Diagonal Matrix");
        else
            System.out.println("Not Diagonal Matrix");
    }
}