package oops;

import oops.Hasarelation1.Address;

public class Hasarelation2 {
	
	static class Student
	{

	    String name;
		Address address; //HAS-A Relationship

		public Student(String name, Address address) {
			this.name = name;
			this.address = address;
		}

		public Student(String string) {
			// TODO Auto-generated constructor stub
		}

		public void disp() {
			// TODO Auto-generated method stub
			
		}
	
		}

	private String name;
	private Object address;

		public void disp()
		{
			System.out.println("Student Name " + name);
			System.out.println("City " + address.city);
			System.out.println("State " + Address.state);
		}
	}

