package oops;

import oops.Onetomany1.Student;

public class Onetomany3 {

	public static void main(String[] args) {
	
		Student s1 = new Student("Kartik");
		Student s2 = new Student("Abhishek");
		Student s3 = new Student("Alok");
		
		Student[] Students = {s1,s2,s3};
		
		Department d = new Department("Computer Science" + Students);
		d.showDetails();
		
		

	}
;
}