package myprjct;

public class StringBuilders {

	public static void main(String[] args) {
		StringBuilder sb=new StringBuilder("Hello");
		//string builder is mutable and it modifies a string without creating a new object
		sb.append("World");  //add character at end
		System.out.println(sb);
		
		sb.insert(5,"!");  //Adds text at a specific position.
		System.out.println(sb); 
		
		sb.delete(0, 2); //Removes characters from the given starting index to ending index (ending index is excluded).
		System.out.println(sb); 
		
		sb.reverse(); //Reverses the existing string.
		System.out.println(sb); 
	}

}
