package javatopics;

public class Mutableconcept {

	public static void main(String[] args) {
		
		String s1 = new String("hello world");
		s1.concat("JAVA");
		System.out.println(s1);
		
		StringBuffer sb1 = new StringBuffer("Kartik");
		System.out.println(sb1);
		
		
		StringBuffer sb2 = new StringBuffer("shivam");
		sb2.append(" Sinha");
		System.out.println(sb2);
		
		
		System.out.println(sb1==sb2);
		System.out.println(sb1.equals(sb2));
		System.out.println(sb1.equals(s1));
		
		
		
	}

}
