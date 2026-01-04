package excepthandprg;

import java.util.Scanner;

import excepthandprg.Division;

class Division
{
	int a;
	int b;
	
	public void Input() 
	{
		System.out.println("This is a Division Program");
		
		Scanner scan = new Scanner(System.in);
		try {
		System.out.println("Enter first Number");
		a=(int) scan.nextFloat();
		System.out.println("Enter Secoond Number");
		b=(int) scan.nextFloat();
		int res = a/b;
		System.out.println("The Result is " + res);
		}
		catch(ArithmeticException e)
		{
			System.out.println("Enter a valid No.");
		}
		catch(NumberFormatException e)
		{
			System.out.println("Enter Only Numbers");
		}
		catch(Exception e)
		{
			System.out.println("Some unexpected Error");
		}
		finally 
		{
			System.out.println("Thank you for using this application");
		}	
	
	}
}

public class Except1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		   Division d = new Division();
           d.Input();
}
	}

