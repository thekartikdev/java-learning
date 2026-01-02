package oops;

import oops.Onetomany1.Student;

class Department
{
	String deptname;
	Student[] students;
	
	public Department(String deptname, Student[] students) {
		this.deptname = deptname;
		this.students = students;
	}
	
	public Department(String string) {
		// TODO Auto-generated constructor stub
	}

	void showDetails()
	{
		System.out.println("Department " + deptname);
		
		for(Student s : students)
		{
			System.out.println("Student " + s.name);
		}
	}
}


public class onetomany2 {

}
