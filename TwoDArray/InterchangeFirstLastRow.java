package TwoDArray;
import java.util.*;

class InterchangeFirstLastRow{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[][] a = new int[n][n];

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                a[i][j] = sc.nextInt();
            } 
        }

        for(int j = 0; j < n; j++) {
            int temp = a[0][j];
            a[0][j] = a[n-1][j];
            a[n-1][j] = temp;
        }

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
    }
}