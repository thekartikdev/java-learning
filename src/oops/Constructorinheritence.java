package oops;

class parent
{
	parent()
	{
		System.out.println("HI! i am the constructor of parent class ");
	}
}

class child extends parent
{
	child()
	{
		System.out.println("Hola! I am the constructor of child class");
	}
}


public class Constructorinheritence {

	public static void main(String[] args) {
		
		child ch = new child();
	}

}
