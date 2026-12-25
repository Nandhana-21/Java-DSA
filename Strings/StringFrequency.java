public class StringFrequency {
    public static void main(String[] args) {
        String[] words = {"Apple", "Ball", "Apple", "Cat", "Ball", "Apple"};
        //for not counting the strings already counted we use boolean
        //initially all values are false by default 
        boolean[] visited = new boolean[words.length];
        for (int i = 0; i < words.length; i++) {
            if (visited[i]) {
                continue;
            }
            int count = 1;
            for (int j = i + 1; j < words.length; j++) {
                if (words[i].equals(words[j])) {
                    count++;
                    visited[j] = true;
                }
            }
            System.out.println(words[i] + " = " + count);
        }
    }
}