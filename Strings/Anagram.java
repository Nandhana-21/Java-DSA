package myprjct;

import java.util.Arrays;

public class Anagram {
	public static void main(String[] args) {
		String s1="listen";
		String s2="silent";
		//string is converted into array
		char a[]=s1.toCharArray();
		char b[]=s2.toCharArray();
		//array is sorted
		Arrays.sort(a);
		Arrays.sort(b);
		if(Arrays.equals(a,b)) {
			System.out.println("Anagram");
		}
		else {
			System.out.println("Not an Anagram");
		}
	}
}
