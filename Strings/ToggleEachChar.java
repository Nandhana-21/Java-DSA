public class ToggleEachChar {

	public static void main(String[] args) {
		//converting upper to lower case and vice versa
		String s="Hello@123";
		String result="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(Character.isUpperCase(ch)) {
				result+=Character.toLowerCase(ch);
			
			}
			else if(Character.isLowerCase(ch)) {
				result+=Character.toUpperCase(ch);
				
			}
			else {
				result+=ch;
			}
		}
		System.out.println(result);
	}

}
