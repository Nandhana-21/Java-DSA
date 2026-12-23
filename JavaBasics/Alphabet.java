package JavaBasics;
import java.util.Scanner;

public class Alphabet {
	    //check alphabet or not
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        char ch = sc.next().charAt(0);
	        // here when I gave a String example Apple,it takes the charAt(0) that is A as the ch
	        if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) {
	            System.out.println("Alphabet");
	        } 
	        else {
	            System.out.println("Not an Alphabet");
	        }
	        sc.close();
	    }
}


