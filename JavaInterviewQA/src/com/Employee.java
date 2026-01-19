package com;

//Employee class
class Employee {
 private String name;
 private int id;
 private double salary;

 // Constructor
 public Employee(String name, int id, double salary) {
     this.name = name;
     this.id = id;
     this.salary = salary;
 }

 // Getters
 public String getName() { return name; }
 public int getId() { return id; }
 public double getSalary() { return salary; }

 // toString() for display
 @Override
 public String toString() {
     return "Employee{name='" + name + "', id=" + id + ", salary=" + salary + "}";
 }
}

//