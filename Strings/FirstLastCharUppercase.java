public class FirstLastCharUppercase {
	public static void main(String[] args) {
		 String s = "hello java world";
		 String result = "";
	        for (int i = 0; i < s.length(); i++) {
	            if (i == 0 || s.charAt(i - 1) == ' ') {
	                result += Character.toUpperCase(s.charAt(i));
	            }
	            else if (i == s.length() - 1 || s.charAt(i + 1) == ' ') {
	                result += Character.toUpperCase(s.charAt(i));
	            }
	            else {
	                result += s.charAt(i);
	            }
	        }
	        System.out.println(result);  
	}

}