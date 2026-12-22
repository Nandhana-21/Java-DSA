package myprjct;

public class StringImmutable {

	public static void main(String[] args) {
		//String does not modify the original string and it cannot be changed once created.
		//Here only Hello will be printed because concat creates new string to store world.
		String s="Hello"; //Concatenation
		s.concat(" World");
		System.out.println(s);
		//here we stored the new string value in s.So it will print
        s=s.concat(" World");
        System.out.println(s);

	}

}
