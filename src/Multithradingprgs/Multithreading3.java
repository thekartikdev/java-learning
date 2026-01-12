package Multithradingprgs;

//Multithreading by implementing Multiple classes to runnable interface

class Demo4 implements Runnable
{
	public void run()
	{
		System.out.println("Sketching started");
		
		for(int i=0; i<3; i++)
		{
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println("Sketching.....");			
		}
			
		System.out.println("Sketching Complketed");
	}
}


class Demo5 implements Runnable
{
	public void run()
	{
		System.out.println("Painting started");
		
		for (int i = 0; i<3; i++)
		{
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println("Painting.....");
		}
		System.out.println("Painting completed");
	}
}


class Demo6 implements Runnable
{
	public void run()
	{
		System.out.println("Outlining Started");
		
		for (int i = 0; i<3; i++)
		{
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println("Outlining.....");
		}
		System.out.println("Drawing Completed");
	}
}

public class Multithreading3 {

	public static void main(String[] args) {

		Demo4 d4 = new Demo4();
		Demo5 d5 = new Demo5();
		Demo6 d6 = new Demo6();
		
		Thread t1 = new Thread(d4);
		Thread t2 = new Thread(d5);
		Thread t3 = new Thread(d6);
		
		t1.start();
		try {
			t1.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		t2.start();
		try {
			t2.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		t3.start();

	}

}

