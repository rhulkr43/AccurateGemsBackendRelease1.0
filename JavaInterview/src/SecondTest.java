import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SecondTest {


	public static void main(String arg[]) {
		String s="aa aa bbvcf   hij";
Map<Character,Long> charfeq=s.chars().mapToObj(c->(char) c).filter(Character::isLetter)
	.map(Character::toLowerCase)
	.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

		
charfeq.forEach((word,count)->
System.out.println(word+" : "+count)
);
				
					
											
												
		
	}
}
