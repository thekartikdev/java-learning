package javatopics;

import java.util.Scanner;

public class Launch4darray {

	public static void main(String[] args) {
Scanner scan = new Scanner (System.in);
int arr[][][][]= new int[2][3][3][2];
for (int i=0; i<arr.length; i++)
{
	for (int j=0; j<arr[i].length; j++)
	{
		for (int k=0; k<arr[i][j].length; k++)
		{
			for (int l=0; l<arr[i][j][k].length; l++)
			{
				System.out.println("Enter marks of university " + i + " College " + j + " Class " + k + " Student " + l );
				arr[i][j][k][l] = scan.nextInt();
			}
		}
	}
}

System.out.println("The marks are shown below");
for (int i=0; i<arr.length; i++)
{
	for (int j=0; j<arr[i].length; j++)
	{
		for (int k=0; k<arr[i][j].length; k++)
		{
			for (int l=0; l<arr[i][j][k].length; l++)
			{
				System.out.println(arr[i][j][k][l] + " " );
			}
		}
	}
}

System.out.println(" ");
	}

}
