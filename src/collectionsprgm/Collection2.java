package collectionsprgm;
import java.util.*;

public class Collection2 {

	public static void main(String[] args) {
		
		HashSet hs = new HashSet();
		
		hs.add(100);
		hs.add(200);
		hs.add(300);
		hs.add(400);
		hs.add(500);
		
		System.out.println(hs);
		//We'll use Iterator to access the objects present in the collection
		
		System.out.println("**************Iterator**********************");
		
		Iterator it = hs.iterator();
		
		while (it.hasNext())
		{
			System.out.println(it.next());
		}
		
		System.out.println("**************ListIterator******************");
		
		LinkedList lil = new LinkedList();
		
		lil.add(100);
		lil.add(200);
		lil.add(300);
		lil.add("Kartik");
		lil.add("IT");
		
		//We'll print the objects in reverse order 
		
		ListIterator litr = lil.listIterator(lil.size());
		
		while (litr.hasPrevious())
		{
			System.out.println(litr.previous());
		}
		
		System.out.println("**************DescendingIterator**************");
		
	    Iterator di = lil.descendingIterator();
	    
	    while (di.hasNext())
	    {
	    	System.out.println(di.next());
	    }
	}
}
