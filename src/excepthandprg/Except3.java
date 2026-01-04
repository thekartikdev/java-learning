package excepthandprg;

class InvalidAgeException extends Exception
{
	InvalidAgeException(String msg)
	{
		super (msg);
	}
	
	static void CheckAge(int age) throws InvalidAgeException 
	{
		if (age <18)
		{
			throw new InvalidAgeException("Age must be 18 or above");
		}
		System.out.println("You are eligible");
	}
}

public class Except3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AgeCheck ac = new AgeCheck();

		try {
			InvalidAgeException.CheckAge(1);
		}
		catch (InvalidAgeException f)
		{ 
			System.out.println("Exception caught: " + f.getMessage());
	}

		System.out.println("Thank you!");

	}

}
