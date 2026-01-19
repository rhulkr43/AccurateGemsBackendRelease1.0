import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Inter {

	public void getSecondheightCount(String[] data) {
		List<Integer> integerList=new ArrayList<Integer>();
		for(String s:data) {
			integerList.add(s.length());
		}
		System.out.println(integerList);
	Optional<Integer> second=	integerList.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst();
	if(second.isPresent()) {
		System.out.println("Second Lenght String is :"+second.get());
	}
	}
	
	public static void main(String[] arg) {
		Inter intg=new Inter();
		String[] data={"abdcesg","rahul","rakedcdsh","raghasdsv","ramesfsh","raj"};
		intg.getSecondheightCount(data);
											
	}
}
