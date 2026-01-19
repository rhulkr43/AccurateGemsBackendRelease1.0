package com.pratham.Approval;

import java.util.*;
import java.util.stream.Stream;

public class InterviewTest {
	
	
	
	public static void main(String arg[]) {
		int[] number= {0,1,1,2,3,5,8,13};
		List<int[]> list=List.of(number);
		
		Stream.iterate(new long[] {0,1}, fib->new long[] {fib[0]+fib[1]})
		.limit(10)
		.map(fib->fib[0])
		.forEach(System.out::println);
		
		
	}
	
	
	
	
	
	

}
