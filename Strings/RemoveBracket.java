import java.util.regex.*;
public class RemoveBracket {

	public static void main(String[] args) {
		String s="(1+2)*(3+4)";
		String result="";
		//using loop
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch != '(' && ch != ')' && ch != '{' && ch != '}' && ch != '[' && ch != ']') {
				result+=ch;
			}
		}
		System.out.println(result);
		//using regex
		String results = s.replaceAll("[(){}\\[\\]]","");
		System.out.println(results);
	}

}
