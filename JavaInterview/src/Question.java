import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class Question {

public static boolean isPrime(int number) {
	return number>1 && IntStream.rangeClosed(2,(int)
			Math.sqrt(number)).allMatch(n->number%n!=0);
}
	
	public static void main(String[] args) {
	  IntStream.iterate(2, i->i+1)
	  .filter(Question::isPrime)
	  .limit(5)
	  .forEach(System.out::println);
	  	
	  

	}

}
