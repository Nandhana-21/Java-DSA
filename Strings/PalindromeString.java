public class PalindromeString {

	public static void main(String[] args) {
		//  count palindrome strings.
		String[] words = {"Apple", "Malayalam", "Orange", "Umbrella", "radar"};
		//changing everything to uppercase
		for (int i = 0; i < words.length; i++) {
            words[i] = words[i].toUpperCase();
        } 
		int count=0;
		//from the array taking the first string and reversing it
		for(int i=0;i<words.length;i++) {
			String rev="";
			for(int j=words[i].length()-1;j>=0;j--) {
				rev=rev+words[i].charAt(j);
			}
			//once reversed comparing it with the string taken from the array
			if (words[i].equals(rev)) {
                count++;
            }
		}
		System.out.println("Palindrome string count:"+count);
			


	}

}
