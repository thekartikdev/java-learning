package oops;

public class Launchstatic {
	
	//static variables
	static int a,b,c;
	
	
	//static block
	static
	{
		System.out.println("This is Static Block");
		a = 20;
		b = 30;
		c = 50;
	}
	
	
	//static method
	static void disp()
	{
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
	}
	
	//instance variables
	int m,n,o;
	
	//non static block
	{
		System.out.println("This is Non Static Block");
		m=90;
		n=87;
		o=77;
		a=33;
	}
	
	//constructor
	Launchstatic()
	{
		System.out.println("This is a constructor");
	}
	
	
	//non static method
	void disp2()
	{
		System.out.println("This is Non Static Method");
		System.out.println(m);
		System.out.println(n);
		System.out.println(o);
		System.out.println(a);
	}
	
	

	public static void main(String[] args) {

		System.out.println("This is main method");
		disp();
		Launchstatic l = new Launchstatic();
		l.disp2();
	}

}
