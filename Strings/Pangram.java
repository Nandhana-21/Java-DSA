import java.util.*;
public class Pangram {

	public static void main(String[] args) {
		//A string that contains all 26 letters of the English alphabet at least once is called a pangram.
		//Eg:The quick brown fox jumps over the lazy dog
		Scanner sc =new Scanner(System.in);
		String s=sc.nextLine();
		s=s.toLowerCase(); //changing to lowercase to make it as all same case
		boolean pangram=true;
		for(char ch='a';ch<='z';ch++) {
			if(s.indexOf(ch)==-1) { //if one letter is missing it is not pangram
				pangram=false;
				break;
			}
		}
		if(pangram) {
			System.out.println("Pangram");
		}
		else {
			System.out.println("Not Pangram");
		}
	}

}
