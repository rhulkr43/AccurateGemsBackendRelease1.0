import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.*;

public class Test {
	public static int getLength(String s) {
		Set<Character> s1=new HashSet<>();
		int length=0;
		for(int i=0;i<s.length();i++) {
			char c=s.charAt(i);
			if(s1.contains(c)) {
				break;
			}
			else {
				s1.add(c);
				length++;
			}
		}
		return length;
	}

public static void main(String arg[]) {
	String abc="abcdabcbb";
		int maxLength=IntStream.range(0, abc.length())
				.map(s->getLength(abc))
				.max()
				.orElse(0);
		System.out.println(maxLength);
}
}
