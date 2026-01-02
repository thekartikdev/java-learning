package oops;

class plane
{
	
	public void fly()
	{	
		System.out.println("Plane is flying");
		}
	
	public void takeOff()
	{
		System.out.println("Plane is taking off");
	}
	
}

class cargoPlane extends plane 
{
	
	public void fly()
	{
		System.out.println("Cargoplane flies at lower altitude");
	}
	
	public void takeOff()
	{
		System.out.println("Cargoplane is taking off");
	}
	
}

class passengerPlane extends plane
{
	
	public void fly()
	{
		System.out.println("Passenger plane flies at high altitude");
	}
	
	public void takeOff() 
	{
		System.out.println("Passenger plane is taking off");
	}
}

class fighterPlane extends plane
{
	
	public void fly()										 
	{
		System.out.println("Fighter plane flies at medium altitude");
	}
	
	public void takeOff() 
	{
		System.out.println("Fighter plane is taking off");
	}
}

class airport
{
	//it is possible only if parent type reference is present
	//plane is the parent reference type and p is the reference variable
	//this is upcasting
	public void permit(plane p)
	{
		p.fly();
		p.takeOff();
	}
}


public class Launchplane {

	public static void main(String[] args) {
		
		cargoPlane cp = new cargoPlane();
		passengerPlane pp = new passengerPlane();
		fighterPlane fp = new fighterPlane();
	
		//this is called polymorphism	
		airport a = new airport();	
		a.permit(cp);
		a.permit(pp);
		a.permit(fp);
	
		//This is not the proper way to apply polymorphism
		//we have to reduce the code size	
		
//		plane p;
//		
//		p=cp;
//		p.fly();
//		p.takeOff();
//		
//		p=pp;
//		p.fly();
//		p.takeOff();
//		
//		p=fp;
//		p.fly();
//		p.takeOff();

	}

}
