package oops;

@FunctionalInterface
interface Alpha1
{
	void beta();
}

public class AnnoyInner {

	public static void main(String[] args) {

		Alpha1 a = new Alpha1() {
			
			public void beta(){
				
				System.out.println("anonymous inner class");
				
			}
			
			};
			a.beta();
		}

	}

