package com;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Countfrequencyofeachword {
	
	public void Countfrequencyofeachword1(String a) {
		Map<String,Long> map=Arrays.stream(a.split(" "))
								.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		System.out.println(map);
		
	}
	
	public void countf(String a) {
		Map<Character,Long> map=Arrays.stream(a.split("")).map(c->(char) c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		
	}
	
	public static void main(String arg[]) {
		Countfrequencyofeachword obj=new Countfrequencyofeachword();
		String text = "apple banana apple orange banana apple";
		obj.Countfrequencyofeachword1(text);
	}

}
