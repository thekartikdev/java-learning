package Multithradingprgs;

//Multithreading using only 1 run()

class Alpha extends Thread
{
	public void run()
	{
		String t = Thread.currentThread().getName();
		
		if (t.equals("BANK"))
		{
		   Banking();
		}
		
		if(t.equals("PRINT"))
		{
			Printing();
		}
		
		if(t.equals("CALC"))
		{
			Calc();
		}
	}
	
	public void Banking()
	{
		System.out.println("Banking Started");
		
		for (int i = 0; i<3; i++)
		{
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println("Banking....");
		}
		System.out.println("Banking Completed");
	}
	
	public void Printing()
	{
		System.out.println("Printing Started");
		
		for (int i=0; i<3; i++)
		{
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println("Printing.....");
		}
		System.out.println("Printing Completed");
	}
	
	public void Calc()
	{
		System.out.println("Calculation Started");
		
		for (int i = 0; i<3; i++)
		{
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println("Calculation....");
		}
		System.out.println("Calculation Completed");
	}
}

public class Multithreading4 {

	public static void main(String[] args) {

		Alpha a1 = new Alpha();
		Alpha a2 = new Alpha();
		Alpha a3 = new Alpha();
		
		a1.setName("BANK");
		a2.setName("PRINT");
		a3.setName("CALC");
		
		a1.start();
		try {
			a1.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		a2.start();
		try {
			a2.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		a3.start();

	}

}
