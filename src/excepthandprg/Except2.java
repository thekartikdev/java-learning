package excepthandprg;

class AgeCheck
{
 static void CheckAge(int age) throws ArithmeticException 
	{
		if (age <=18)
		{
			throw new ArithmeticException("Age must be 18 or above");
		}
		System.out.println("You are eligible");
	}
}
public class Except2 {
	
	public static void main(String[] args) {
		
		AgeCheck ac = new AgeCheck();

		try {
			AgeCheck.CheckAge(19);
		}
		catch (ArithmeticException e)
		{ 
			System.out.println("Exception caught: " + e.getMessage());
	}

		System.out.println("Thank you!");
	}


		
	}


