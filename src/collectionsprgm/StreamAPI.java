package collectionsprgm;
import java.util.*;

public class StreamAPI {

	public static void main(String[] args) {
		
List <Integer> li = Arrays.asList(1,2,3,4,5,6,7);

li.stream()
.filter(n -> n % 2 == 0)
.map(n -> n * 2)
.forEach(System.out::println);


List <String> name = Arrays.asList("Kritesh", "Kartik");

name.stream()
.map(n -> n.toUpperCase())
.forEach(System.out::println);

	}

}
