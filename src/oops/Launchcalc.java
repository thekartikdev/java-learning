package oops;

import java.util.Scanner;

abstract class shapes{
	
	float area;
	abstract void input();
	abstract void compute();
	void disp()
	{
		System.out.println("The area is " + area + "cm sq. units");
	}
}

 class rectangle extends shapes
{

float len;
float brd;

void input()
{
	Scanner scan = new Scanner(System.in);
	System.out.println("Enter length of rectangle");
	len=scan.nextFloat();
	System.out.println("Enter breadth of rectangle");
	brd=scan.nextFloat();
}
	
void compute()
{
	area = len*brd;
}
}


class square extends shapes
{
	float len;
	
	void input()
	{
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the length of square");
		len=scan.nextFloat();
	}
	
	void compute()
	{
		area = len*len;
	}
}

 class circle extends shapes
{
	float rad;
	final float pi=3.14f;
	
	void input()
	{
		Scanner scan = new Scanner(System.in);
		System.out.println("enter the radius of circle");
		rad=scan.nextFloat();
	}
	
	void compute()
	{
		area = pi*rad*rad;
	}
}

class geometery
{
	void permit(shapes s)
	{
		s.input();
		s.compute();
		s.disp();
	}
}

public class Launchcalc {

	public static void main(String[] args) {
		
		rectangle r = new rectangle();
		square s = new square();
		circle c = new circle();
		
		geometery g = new geometery();
		g.permit(r);
		g.permit(s);
		g.permit(c);
		
		System.out.println();
		System.out.println("Program banate time bhi mujhe tumhari yaad aa rahi hai");
	}

}
