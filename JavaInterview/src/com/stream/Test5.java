package com.stream;

import java.util.*;
import java.util.stream.Collectors;

public class Test5 {

	
	public static void main(String arg[]) {
		List<Cutomer> list=new ArrayList<>();
		Cutomer cus=new Cutomer(1,"Rahul","IT");
		Cutomer cus1=new Cutomer(2,"Suraj","IT");
		Cutomer cus3=new Cutomer(3,"Naveen","HR");
		Cutomer cus2=new Cutomer(1,"Rahul","IT");
		list.add(cus);
		list.add(cus1);
		list.add(cus3);
		list.add(cus2);
		List<Cutomer> list1=list.stream()
													.distinct()
													.collect(Collectors.toList());
		System.out.println(list1.toString());
												
													
		
		
		
	}
}
