package interview;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class First {

	public static void main(String[] args) {
	       List<Integer> list = new ArrayList<>(Arrays.asList(0, 1, 0, 3, 12));
	        
	        // Using Java 8 Stream API
	        List<Integer> nonZeros = list.stream()
	                                     .filter(i -> i != 0)
	                                     .collect(Collectors.toList());

	        long zeroCount = list.stream()
	                             .filter(i -> i == 0)
	                             .count();

	        // Add zeros at the end
	        for (int i = 0; i < zeroCount; i++) {
	            nonZeros.add(0);
	        }

	        System.out.println(nonZeros);  // Output: [1, 3, 12, 0, 0]
	    }
	
	
	
}
