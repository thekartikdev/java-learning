package oops;

class Snigdha
{
	public void feelings() {
		
		System.out.println("I Have Feelings For YOU<3");
		System.out.println("I feel very good after talking to you");
	}
	
     void snigdha()
	{
		System.out.println("I Love YOU<3");
	}
	
	class FeelingsFor extends Snigdha
	{
		
		public void feelings()
		{
			System.out.println("I always think about those nights on which we talked and sacrificed our sleep cycle ");
		}
		
		public void smile()
		{
			System.out.println("Your texts always give me the reason to smile");
		}
	}
	
	class Kartik extends Snigdha
	{
		public void princess()
		{
			System.out.println("Everyone has eyes but Nobody can see you the way i do");
			System.out.println("evryone can predent to be the best person but no one could give you the princess treatment which i want to give you everyday,everytime");
		}
	}
}


public class Launchinheri {

	public static void main(String[] args) {
		
		Snigdha outer = new Snigdha();
		Snigdha.FeelingsFor sp = outer.new FeelingsFor();
		
		sp.feelings();
		sp.smile();
	}
	
}
