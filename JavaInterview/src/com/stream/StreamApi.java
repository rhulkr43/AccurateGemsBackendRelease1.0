package com.stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class StreamApi {
	
	
	public void getFirstDataFromListAndLast(List<Integer> list) {
		Optional<Integer> firstList=list.stream().findFirst();
		if(!firstList.isEmpty()) {
			System.out.println("First From Array List :"+firstList.get());
		}
		int n=4;
		int nth=list.stream()
				.skip(n)
				.findFirst().orElseThrow();
		System.out.println("Last From Array List :"+nth);
		
	}
	public void uniquefromlist(List<Integer> list) {
		List<Integer> unique=list.stream().distinct().collect(Collectors.toList());
		System.out.println(unique);
		
	}
	public void shortrd(List<Integer> list) {
		 List<Integer> sortedList=	list.stream().sorted().collect(Collectors.toList());
		System.out.println(sortedList);
		 List<Integer> sortedList1=	list.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
			System.out.println(sortedList1);
		
	}
	
	public void ConsecutiveSum(List<Integer> list) {
	List<Integer> sumsq=	IntStream.range(0, list.size()-1)
		.mapToObj((i->list.get(i)+list.get(i+1))).collect(Collectors.toList());
		System.out.println("ConsecutiveSum"+sumsq);
	}
	
	public void minMaxAverage(List<Integer> list) {
		int min=list.stream()
				.min(Integer::compareTo)
				.orElseThrow();
		System.out.println("Min Numbe from list =>" +min);
		int max=list.stream()
				.max(Integer::compareTo)
				.orElseThrow(null);
		System.out.println("Max Numbe from list =>" +max);
		
		
		int sum=list.stream()
				.mapToInt(Integer::intValue)
				.sum();
		System.out.println("Sum Numbe from list =>" +sum);
		int no=1;
	Integer secondHeight=list.stream()
			.distinct()
			.sorted(Comparator.reverseOrder())
			.skip(no)
			.findFirst()
			.orElseThrow();
			System.out.println("secondHeight Numbe from list =>" +secondHeight);
			
		
		
				
	}
	
	

	 
	public static void main(String arg[]) {
		List<Integer> list=Arrays.asList(1,3,2,5,3,2,4,50,60);
		StreamApi StreamApi1=new StreamApi();
		StreamApi1.getFirstDataFromListAndLast(list);
		StreamApi1.uniquefromlist(list);
		StreamApi1.shortrd(list);
		StreamApi1.ConsecutiveSum(list);
		
		StreamApi1.minMaxAverage(list);
	}

}
