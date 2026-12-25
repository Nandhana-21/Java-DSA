public class DuplicateString {

	public static void main(String[] args) {
		String[] words = {"Apple", "Ball", "Apple", "Umbrella", "Cat","Ball"};
		for(int i=0;i<words.length-1;i++) {
			for(int j=i+1;j<words.length;j++) {
				if(words[i].equals(words[j])) {
					System.out.println("Duplicate Strings:"+words[i]);
				}
			}
		}


	}

}
