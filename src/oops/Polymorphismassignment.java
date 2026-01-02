package oops;

class animal
{
	public void eat()
	{
		System.out.println("Animal Eats other animals");
	}
	
	public void sleep()
	{
		System.out.println("Animal sleeps at night");
	}
}

class tiger extends animal
{
	public void eat()
	{
		System.out.println("Tiger eats deer");
	}
}

class monkey extends animal
{
	public void eat()
	{
		System.out.println("Monkey eats bananas");
	}
}

class deer extends animal
{
	public void eat()
	{
		System.out.println("Deer eats grass");
	}
}

class forest
{
	public void forestcall(animal a)
	{
		a.eat();
	}
	
}


public class Polymorphismassignment {
	
	public static void main(String[] args) {
		
		tiger t = new tiger();
		monkey m = new monkey();
		deer d = new deer();
		
		forest f = new forest();
		
		f.forestcall(t);
		f.forestcall(m);
		f.forestcall(d);
		
	}
	
}

