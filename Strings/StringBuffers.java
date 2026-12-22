package myprjct;

public class StringBuffers {

	public static void main(String[] args) {
		//the class used to modify a string is string buffer and it is mutable
		//it modifies the existing object that is created
		StringBuffer sb = new StringBuffer("java");
		sb.append("Programming");
		sb.insert(4,"Language");
		System.out.println(sb);
		
	}

}
