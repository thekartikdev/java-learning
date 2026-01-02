package oops;

import oops.Hasarelation1.Address;
import oops.Hasarelation2.Student;

public class Hasarelation12 {
	
	//Hasarelation1
	//Hasarelation2
	
	public static void main(String[] args) {

		Address addr = new Address("Mumbai", "Maharashtra");
		Student st = new Student("Kartik", addr);
		
		st.disp();
		
	}

}
