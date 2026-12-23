public class NonRepeatingChar {

	public static void main(String[] args) {
		String s="Programming";
		for(int i=0;i<s.length();i++) {
			int count=0;
			char ch=s.charAt(i);
			for(int j=0;j<s.length();j++) {
				if(ch==s.charAt(j)) {
					count++;
				}
			}
			if(count==1) {
				System.out.print(ch);
			}
		}
	}
}