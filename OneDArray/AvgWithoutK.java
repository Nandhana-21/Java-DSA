package OneDArray;

import java.util.Scanner;

//Given N numbers and an integer K, remove the K smallest and K largest numbers from the list.
//Find and print the average of the remaining numbers with 6 decimal places.
public class AvgWithoutK {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        while (t-- > 0) {
            int n = scanner.nextInt();
            int k = scanner.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = scanner.nextInt();
            }
            // your code goes here
            for(int i=0;i<a.length;i++){
                for(int j=0;j<a.length;j++){
                    if(a[i]>a[j]){
                        int temp=a[i];
                        a[i]=a[j];
                        a[j]=temp;
                    }
                }
            }
            double sum = 0;
            for (int i = k; i < n - k; i++) {
                sum = sum + a[i];
            }
            double avg = sum / (n - 2 * k);
            System.out.printf("%.6f%n", avg);
        }
    }
}
