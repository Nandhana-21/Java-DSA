public class SortStrings {

	public static void main(String[] args) {
		// Sort Strings Alphabetically
		String[] words = {"Apple", "Ball", "Orange", "Umbrella", "Cat"};
		for(int i=0;i<words.length;i++) {
			for(int j=i+1;j<words.length;j++) {
				if(words[i].charAt(0)>words[j].charAt(0)) {
					String temp=words[i];
					words[i]=words[j];
					words[j]=temp;
				}
			}
		}
		for (int i = 0; i < words.length; i++) {
            System.out.println(words[i]);
        }


	}

}
