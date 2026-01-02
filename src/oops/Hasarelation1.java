package oops;

public class Hasarelation1 {
	
	//dependent object
	//static because main class (Hasarelation12) main method is static 
	//static can't access non static
static class Address
{
   public String city;
	public static String state;
	

	public Address(String city, String state) {
		this.city = city;
		this.state = state;
	}
	
	}

}
