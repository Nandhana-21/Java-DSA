package myprjct;

public class RemoveDuplicateString {

	public static void main(String[] args) {
		String s="Programming";
		String result="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			//-1 means not found that is the charcter exist or not
			//indexOf() here used for searching in the result string
			if(result.indexOf(ch)==-1) {
				result=result+ch;
			}
		}
		System.out.println(result);
	}
}


