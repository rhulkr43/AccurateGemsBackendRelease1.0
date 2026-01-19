import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class First4 {
	
	public void count(List<String> s) {
		Map<String,Long> freq=s.stream()
				.collect(Collectors.groupingBy(w->w,Collectors.counting()));
		
		Map.Entry<String,Long> maxEntry=freq.entrySet().stream().max(Map.Entry.comparingByValue()).get();
				System.out.println(maxEntry);
				
				
	}
	
	public void findCommon(String s,String s1) {
		Set<Character> set=s.chars().mapToObj(c->(char) c).collect(Collectors.toSet());
		Set<Character> set1=s1.chars().mapToObj(c->(char) c).collect(Collectors.toSet());
		set.retainAll(set1);
		System.out.println(set);
	}
	public static void main(String arg[]) {
		First4 obj=new First4();
		String data[]={"Pen", "Eraser", "Note Book", "Pen", "Pencil", "Pen", "Note Book", "Pencil"}	;
		List<String> list=Arrays.asList(data);
		obj.count(list);
		String str1 = "ABCDCD";
		 
		String str2="CDEFD";
		 
		obj.findCommon(str1, str2);
		
		
	}

}
