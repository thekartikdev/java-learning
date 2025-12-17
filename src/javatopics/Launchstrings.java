package javatopics;

public class Launchstrings {

	public static void main(String[] args) {
	
		
		String str = new String("Hello World");
		System.out.println(str);

		
		String s1 = "shivam";
		String s2 = "shivam";
		
		System.out.println(s1==s2);
		
		
		
		String s3 = new String("shivam");
		
		System.out.println(s1==s3);
		
		
		String s4 = new String("kartik");
		
		System.out.println(s1.equals(s4));
		
		
		String s5 = new String("Kartik");
		
		System.out.println(s4.equalsIgnoreCase(s5));
		
		
		System.out.println(s1.compareTo(s2));
		System.out.println(s1.compareTo(s3));
		System.out.println(s1.compareTo(s4));
		System.out.println(s1.compareTo(s5));
		
		
		
	}

}
