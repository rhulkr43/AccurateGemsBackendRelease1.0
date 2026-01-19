import java.sql.Connection;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class single {

	public static void main(String[] arg) {
		List<String> names = Arrays.asList("Alice", "Bob", "Aharlie", "Anna", "Brian", "Chad");
		List<String> toUpper=names.stream().map(String::toUpperCase).toList();
		
		Map<Character,Long> list=names.stream()
																.collect(Collectors.groupingBy(p->p.charAt(0),Collectors.counting()));
		
		list.forEach((k,v)->System.out.println(k+" : "+v));
		System.out.println("toUpper"+toUpper);
				
	
		
	}
}
