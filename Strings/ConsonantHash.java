package myprjct;

public class ConsonantHash {

	public static void main(String[] args) {
		//change consonant to #
		String s="Hello";
		String vowels="a,e,i,o,u,A,E,I,O,U";
		for(int i=0;i<s.length();i++) {
			for(int j=0;j<vowels.length();j++) {
				if(s.charAt(i)==vowels.charAt(j)) {
					System.out.print("#");
				}
			}
			
			
		}
	}

}
