package excepthandprg;

import java.util.Scanner;

class PaiseNhiHaiException extends Exception
{
	PaiseNhiHaiException(String msg)
	{
		super(msg);
	}
	
	static void ToteBag() throws PaiseNhiHaiException
	{
		System.out.println("Gift dena hai nn birthday ke liye");
		System.out.println("Bhaii Paisa Nikaalo Sab");
		System.out.println("Woh ToteBag 1500 ka hai sala");
		int Abhishek;
		int Kartik = 100;
		int Alok;
		int paise;
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Abhishek Paisa Do");
		Abhishek = scan.nextInt();
		System.out.println("Bhaii Mai 100 rupees he de skta hu");
		System.out.println("Alok se le ab");
		Alok = scan.nextInt();
		
		paise = Abhishek + Alok + Kartik;
		
		System.out.println("Total mila ke " + paise + " ho rha hai");
		
		int totebag = 1500;
		
		if (totebag>paise)
		{
			throw new PaiseNhiHaiException("Bhai koi chara nhi hai Mungfali ka packet de denge ");
		}
		
		else
		{
			System.out.println("Itna dene ke baad party acha nhi hua toh tumko he maarenge");
		}
	}
}

public class Except5 {

	public static void main(String[] args) {
		
	 try {
		PaiseNhiHaiException.ToteBag();
	 } catch (PaiseNhiHaiException e) 
	 {
		 System.out.println(e.getMessage());
	 }
	 finally 
	 {
		 System.out.println();
		 System.out.println("Chal itna he tha fut le ab");
	 }


	}

}
