package com.java.lambda.StreamAPI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class StreamListSorting {

    public static void main(String[] args) {

        List<String> fruits = Arrays.asList(
                "Apple",
                "Mango",
                "Orange",
                "Grapes",
                "Banana"
        );


        // Sorting String list using Stream API in Ascending order

        System.out.println("StreamAPI using Comparator"); // not sorted
        fruits.stream().sorted(Comparator.naturalOrder()).forEach(System.out::println);

        // here using lambda Expression
        System.out.println("StreamAPI using Lambda");
        fruits.stream().sorted((s1,s2)-> s1.compareTo(s2)).forEach(System.out::println);


        // Sorting String list using Stream API in Descending order
        System.out.println("StreamAPI using Lambda Descending");
        fruits.stream().sorted((s1,s2)-> s2.compareTo(s1)).forEach(System.out::println);


        // Using Comparator
        System.out.println("StreamAPI using Comparator"); // not sorted
        fruits.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);


        // Sorting with particular column of table

        List<Employee> employees = Arrays.asList(
                new Employee(2, "John", 30, 55000),
                new Employee(3, "Aman", 28, 60000),
                new Employee(4, "Sara", 35, 75000),
                new Employee(5, "Rohan", 26, 48000),
                new Employee(1, "Pranay", 25, 45000)
        );

        System.out.println(employees);


        // Sort Employee by their salary Ascending Order

        System.out.println("// Sort Employee by their salary Ascending Order");
        List<Employee>employees1= employees.stream().sorted(Comparator.comparing(Employee::getSalary)).collect(Collectors.toList());
        System.out.println(employees1);

        // Sort Employee by their salary Descending Order
        System.out.println(" // Sort Employee by their salary Descending Order");
        List<Employee>employees2= employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).collect(Collectors.toList());
        System.out.println(employees2);


        // Sort Employee by their age Ascending Order
        System.out.println("Sort Employee by their age Ascending Order");
        List<Employee>employees3= employees.stream().sorted(Comparator.comparing(Employee::getAge)).collect(Collectors.toList());
        System.out.println(employees3);
    }
}

