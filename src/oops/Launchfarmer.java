package oops;

import java.util.Scanner;

class farmer
{
	private float pa;
	private float td;
	private float si;
	private static float ri; //static variable -----> class variable
	
	static
	{
		ri = 5.0f;
	}
	
	
	public void acceptInput() {
		
		Scanner scan = new Scanner(System.in);
		System.out.println("Dear farmer kindly enter your amount");
		pa=scan.nextFloat();
		
		System.out.println("Dear farmer kindly enter time duration");
		td=scan.nextFloat();
	}
	
	
	public void compute() {
		
		si=(pa*td*ri)/100;
	}
	
	
	public void disp() {
		
		System.out.println("Simple Interest is " + si);
	}
	
	
	
}



public class Launchfarmer {

	public static void main(String[] args) {


		farmer f1 = new farmer();
		farmer f2 = new farmer();
		
		f1.acceptInput();
		f1.compute();
		f1.disp();
		
		
		f2.acceptInput();
		f2.compute();
		f2.disp();
		
	}

}
