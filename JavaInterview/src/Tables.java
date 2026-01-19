import java.util.Scanner;
import java.util.stream.IntStream;

public class Tables {
	
	public static void main(String [] arg) {
		Scanner s=new Scanner(System.in);
		
		System.out.println("Enter the Upper Limit");
		int limit=s.nextInt();
		IntStream.rangeClosed(1, limit).filter(i->(3*i)<limit).forEach(i->System.out.println(3*i));
	}
}
	
