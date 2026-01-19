import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class SumOfNoneRepatableList {

	public void sumOfnoneRepetable(List<Integer> list) {
		Optional<Integer> sum=list.stream()
				.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
				.entrySet().stream()
				.filter(p->p.getValue()==1)
				.map(Map.Entry::getKey)
				.reduce((a,b)->a+b);
if(sum.isPresent()) {
	System.out.println("Sum Is :"+sum.get());
}else {
	System.out.println("Unique Not FOund");
}
	}
public void sumOfnoneChar(String list) {
	List<Character> newlist=list.chars().mapToObj(c->(char) c)
		.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
		.entrySet().stream()
		.filter(p->p.getValue()==1)
		.map(Map.Entry::getKey)
		.collect(Collectors.toList());

System.out.println(newlist);
}
	
public void sumofCOnsu(List<Integer> list) {
	List<Integer> list1=IntStream.range(0,list.size()-1)
									.mapToObj(i->list.get(i)+list.get(i+1))
									.collect(Collectors.toList());
	System.out.println(list1);
									}

	public static void main(String arg[]) {
		SumOfNoneRepatableList ob=new SumOfNoneRepatableList();
		List<Integer> list=Arrays.asList(2,3,1,4,3,4,2,5,3); 
		
		ob.sumOfnoneRepetable(list);
		ob.sumofCOnsu(list);
	ob.sumOfnoneChar("Rasdjfdjodnfjdsnfd");
	
	}
}
