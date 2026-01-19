import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SecondHeighestFromWord {
	
	public static void main(String arg[]) {
		String s= "i am a good programmer";
		String secondhei=Arrays.stream(s.split("\\s")).distinct()
				.sorted(Comparator.comparingInt(String::length).reversed())
				.skip(1)
				.findFirst()
				.orElse(null);
		System.out.println("Seond heighest :"+secondhei);
	}

}
