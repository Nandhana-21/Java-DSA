package JavaBasics;

import java.util.*;

public class SwapWithoutTemp {
	//swap two numbers without temp var
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        a = a + b;
        b = a - b;
        a = a - b;
        System.out.println("After Swapping Without temp");
        System.out.println(a);
        System.out.println(b);
		sc.close();
	}
}
