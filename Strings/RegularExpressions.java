package myprjct;
import java.util.regex.*;
public class RegularExpressions {

	public static void main(String[] args) {
		//Regex are patterns used to search, match and validate text in a string.
		String s="Hello123";
		
		//going to search 1,2,3 is there or not
		//For this we are using pattern class to search
		Pattern p=Pattern.compile("[0-9]+");
		
		//for comparing the created pattern with the string we use matcher
		Matcher m=p.matcher(s);
		
		//find is a method for checking whether the pattern we gave is there in string
		if(m.find()) {
			System.out.println("Found:"+m.group());
		}
		else {
			System.out.println("Not valid");
		}
		
		//Check whether the string contains only numbers
		String st="12345";
		//matches is a inbuilt func
		if(st.matches("[0-9]+")) {
			System.out.println("Only Numbers");
		}
		else {
			System.out.println("Not Only Numbers");
		}
		
	}

}
//There are many other regex symbols
