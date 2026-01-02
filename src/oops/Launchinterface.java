package oops;

public class Launchinterface {
	
	interface Animal 
	{
		void eat();
	}
	
	static class Dog implements Animal 
	{
		public void eat() 
		{
           System.out.println("Dog Eats Food");
		}
		
	}
   

	public static void main(String[] args) {

		Animal a = new Dog();
		a.eat();
		}
}
