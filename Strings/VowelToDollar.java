package myprjct;
import java.util.*;
public class VowelToDollar {

	public static void main(String[] args) {
		//converting vowels to $
		String s="Hello";
		String result="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') {
				result=result+"$";
			}
			else {
				result=result+ch;
			}
		}
		System.out.println(result);
		
		//using inbuilt function
		String str="Java";
		String res=str.replaceAll("[aeiouAEIOU]","\\#");
		System.out.println(res); 
	}

}

