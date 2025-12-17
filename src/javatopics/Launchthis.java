package javatopics;
class Alien {
	private int age;
	private String name;
	
	
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		if (age>0) {
		this.age = age;
		}
		else {
			System.out.println("Invalid Age");
		}
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	
	
}


public class Launchthis {

	public static void main(String[] args) {

		Alien a = new Alien();
		a.setAge(100);
		System.out.println(a);
		a.setName("Shivam");
		System.out.println(a);
		
		
	}

}
