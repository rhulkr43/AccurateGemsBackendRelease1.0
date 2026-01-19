package com.pratham.Approvalsaat;

import java.util.Arrays;

public class ImmutableClass {
	
	public static void main(String[] arg) {
		int[] nums  = {1,1,2,2,2,3};


		int sum=Arrays.stream(nums)
						.distinct()
						.reduce(0, (a,b)->a+b);
		
					
		System.out.println(sum);
	}

}
