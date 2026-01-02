package oops;

interface A
{
	void show();
}

public class LambadExpress {

	public static void main(String[] args) {
		
		A lam = () -> System.out.println("Hello world");
		lam.show();

	}

}
