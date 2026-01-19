import java.util.stream.Stream;

public class SwapTwoNumber {

public void swapNumber(String a,String b) {
	System.out.println("Before == : "+a+"="+b);
	a=a+b; //Rahul Singh
	b=a.substring(0, a.length()-b.length()); /// Singh
	a=a.substring(b.length());
	System.out.println("After == :"+a+"="+b);
	
}




	
	
	public static void main(String arg[]) {
//		String a="Rahul";String b="Singh";
//		SwapTwoNumber ob=new SwapTwoNumber();
//		ob.swapNumber(a, b);
		Stream.iterate(new long[] {0,1}, fib->new long[] {fib[1],fib[0]+fib[1]}).limit(10)
		.map(fib->fib[0])
		.forEach(System.out::println);
		
	}
	}
	

