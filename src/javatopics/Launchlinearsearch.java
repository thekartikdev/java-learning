package javatopics;

public class Launchlinearsearch {

	public static void main(String[] args) {
		int arr[]= {20,30,40,50,60,70};
		int key = 50;
		
		for(int i=0; i<arr.length; i++)
		{
			if (key == arr[i])
			{
				System.out.println("Key is found at " + i + " place");
				System.exit(0);
			}
		}
       System.out.println("Key does not found");
	}

}
