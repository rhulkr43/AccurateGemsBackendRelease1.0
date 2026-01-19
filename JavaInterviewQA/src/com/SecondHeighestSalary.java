package com;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class SecondHeighestSalary {



	//
	
	public static void main(String arg[]) {
		 List<Employee> employeeList = new ArrayList<>();
Employee emp=new Employee("Alice", 101, 50000);
Employee emp1=new Employee("Bob", 102, 60000);
Employee emp2=new Employee("Charlie", 103, 55000);
Employee emp3=new Employee("David", 104, 70000);
Employee emp4=new Employee("Eve", 105, 65000);
	        // Add employees
	        employeeList.add(emp);
	        employeeList.add(emp1);
	        employeeList.add(emp2);
	        employeeList.add(emp3);
	        employeeList.add(emp3);
	        
	        Optional<Double> secondHighest = employeeList.stream()
	        	    .map(Employee::getSalary)
	        	    .distinct()
	        	    .sorted(Comparator.reverseOrder())
	        	    .skip(1)
	        	    .findFirst();
	        if(secondHighest.isPresent()) {
	        	System.out.println("Second Heihest Salary ="+secondHighest.get())q;
	        }

	}
}
