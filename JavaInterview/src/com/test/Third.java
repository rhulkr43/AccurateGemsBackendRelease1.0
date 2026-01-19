package com.test;

import java.util.stream.IntStream;

public class Third {
	int s=200;
	int s1=250;
	
	public static boolean isPrime(int number) {
		if(number<=1) return false;
		return IntStream.range(2, (int)Math.sqrt(number)).allMatch(n->number%n!=0);
		
	}
	
	public static void main(String arg[]) {
		int s=200;
		int s1=250;
		
		IntStream.range(200, 250).
		filter(Third::isPrime)
		.forEach(System.out::println);
	}
	
	

}
