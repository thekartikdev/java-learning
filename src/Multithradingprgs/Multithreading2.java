package Multithradingprgs;

//Multithreading by extending multiple classes to Thread class 

class Demo1 extends Thread
{
	public void run()
	{
		System.out.println("Cooking Started");
		
		for(int i=0; i<3; i++)
		{
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println("Cooking.....");
		}
		System.out.println("Cooking completed");
	}
}


class Demo2 extends Thread
{
	public void run()
	{
		System.out.println("Eating Started");
		
		for(int i=0; i<3; i++)
		{
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println("Eating.....");
		}
		System.out.println("Eating completed");
    }
}


class Demo3 extends Thread
{
	public void run()
	{
		System.out.println("Sleep Started");
		
		for(int i=0; i<3; i++)
		{
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println("Sleeping.....");
		}
		System.out.println("Wake up");
    }
}

public class Multithreading2 {

	public static void main(String[] args) {

		Demo1 d1 = new Demo1();
		Demo2 d2 = new Demo2();
		Demo3 d3 = new Demo3();
		
		Thread t1 = new Thread(d1);
		Thread t2 = new Thread(d2);
		Thread t3 = new Thread(d3);
		
		//join() --> Make the thread wait for others 
		// without using join() causes synchronization problem
		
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

	//waste of CPU time cycle
}
