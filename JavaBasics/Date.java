package JavaBasics;

import java.util.Scanner;

public class Date {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int d =sc.nextInt();
        int m=sc.nextInt();
        int y=sc.nextInt();
        if((d>=1 && d<=31) && (m>=1 && m<=12)) {
        	if(d==29 && m==2) {
        		if(y%400==0)
        			System.out.println("Valid date");
        		else if(y%4==0 && y%100!=0)
        			System.out.println("Valid date");
        		else
        			System.out.println("InValid date");
        	}
        	else {
        		System.out.println("Valid date");
        	}
        }
        else
        	System.out.println("InValid date");
        sc.close();
    }
}