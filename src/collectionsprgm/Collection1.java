package collectionsprgm;
import java.util.*;


public class Collection1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList al = new ArrayList();
		al.add(0, al);  
		al.add("hello");
		al.addFirst(1);
		al.addLast("Bye");
		System.out.println(al);
		
		
		LinkedList li = new LinkedList();
		li.add("Hello");
		li.addFirst(123);
		li.addLast(99);
		li.addAll(li);
		li.add(2, "second");
		System.out.println(li);
		
		
		ArrayDeque ad = new ArrayDeque();
		ad.add("hiiiii");
		ad.addFirst(123);
		ad.addLast(890);
		ad.addAll(li);
		System.out.println(ad);
		
		try {
		PriorityQueue pq = new PriorityQueue();
		pq.add("aloha");
		pq.addAll(pq);
		System.out.println(pq);
		}
		catch(Exception e)
		{
			e.getStackTrace(); 
		}
		
		try {
		TreeSet ts = new TreeSet();
		ts.add(12345);
		ts.addFirst("hello");
		ts.addLast("Bye");
		ts.addAll(ad);
		System.out.println(ts);
		}
		catch(Exception e)
		{
			e.getStackTrace();
		}
		
	}

}
