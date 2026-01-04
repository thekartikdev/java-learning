package excepthandprg;

import java.util.Scanner;

 class Account
{
	static int bal = 5000;
	static int wa;
	
	static void checkBal() throws Exception
	{
		System.out.println("Welcome to ATM");
		System.out.println("Enter Amount Required");
		
		try {
		Scanner scan = new Scanner(System.in);
		wa=scan.nextInt();
		
		if (wa>bal)
		{
			System.out.println("Enter A Valid Amount");
			throw new Exception("Don't Be Oversmart!");
		}
		else {
			System.out.println("Here's your amount");
		}
		}
		catch(Exception e)
		{
			System.out.println("Not Enough Money " + e.getMessage());
		}
		finally
		{
			System.out.println("Thanks For Using");
		}
	}
}

public class Except4 {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub

		Account a = new Account();
		try {
			a.checkBal();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
