package com.streamey;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Test {

	
	
	public static void main(String[] args) {
		
		List<Student> list=new ArrayList<Student>();
		Student s=new Student();
		s.setId(1);
		s.setMarkes(40);
		s.setName("abc");
		list.add(s);
		Student s1=new Student();
		s1.setId(2);
		s1.setMarkes(60);
		s1.setName("abc1");
		list.add(s1);
		System.out.println(list.toString());
		
		
		
		

	}

}
