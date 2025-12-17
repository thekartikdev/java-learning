package javatopics;

import java.util.Scanner;

public class launcharray {

	
	int a[] = new int[10];
	
	Scanner scan = new Scanner (System.in);
	
	
public void takemarks() {

for(int i=1; i<=5; i++ ) {
System.out.println("Please enter marks of student" + i);
a[i] = scan.nextInt();
}

System.out.println("The marks of the following students are as following");
for (int i=1; i<=5; i++) {
	System.out.print( a[i] + " ");
}
}


public static void main (String[] args) {
	launcharray obj = new launcharray();
	obj.takemarks();
}
}