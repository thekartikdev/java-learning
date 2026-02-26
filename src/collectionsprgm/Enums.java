package collectionsprgm;

enum Gender 
{
	MALE , FEMALE , OTHERS;
}

public class Enums {
	
	enum week 
	{
		SUNDAY,MONDAY,TUESDAY,WEDNESDAY,THURSDAY,FRIDAY,SATURDAY;
	}
	
	enum results
	{
		PASS , FAIL , INVALIDRESULTS;
		
		int Marks;
		
		public void SetMarks(int Marks)
		{
			this.Marks = Marks;
		}
		
		public int GetMarks()
		{
			return Marks;
		}
		
		results()
		{
			System.out.println("Constructor is running");
		}
	}

	public static void main(String[] args) {

		int g = Gender.MALE.ordinal();
		System.out.println(g);
		

		int w = week.FRIDAY.ordinal();
		System.out.println(w);
		
		
		results.PASS.SetMarks(99);
		int m = results.PASS.GetMarks();
		System.out.println(m);
		
		
		Gender[] gr = Gender.MALE.values();
		
		for(Gender gg : gr )
		{
			System.out.println(gg + "" + gg.ordinal());
		}
		
		
		results r = results.PASS;
		
		switch(r)
		{
		
		case PASS : System.out.println("Passed");
		break;
		
		case FAIL : System.out.println("Failed");
		break;
		
		case INVALIDRESULTS : System.out.println("No Results");
		break;
		
		}
		

	}

}
