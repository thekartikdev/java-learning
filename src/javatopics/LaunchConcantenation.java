package javatopics;

public class LaunchConcantenation {

	public static void main(String[] args) {
		
		String s1 = "kartik";
		String s2 = "sinha";
		String s3 = s1 + s2;
		
		String s4 = "kartik" + s2;
		
		System.out.println(s1==s3);
		System.out.println(s1==s2);
		System.out.println(s1==s4);
		System.out.println(s1==s2);
		System.out.println(s3==s4);
		
		
		
		
		String s10 = "Kartik" + " Sinha";
		String s11 = " loves ";
		String s12 = "Snigdha" + " Prabha";
		
		System.out.println(s10 + s11 + s12);
		
		
		
		//some built in methods in java
		
		String s15 = new String("JitendraKumarSinha"); 
		System.out.println(s15.toLowerCase());
		System.out.println(s15.toUpperCase());
		System.out.println(s15.charAt(5));
		//System.out.println(s15(5));
		System.out.println(s15.substring(3,7));
		System.out.println(s15.startsWith("J"));
		System.out.println(s15.endsWith("k"));
		
		String s17 = new String("kritesh");
		s17.concat("sinha");
		System.out.println(s17);
		
		
	}
}
