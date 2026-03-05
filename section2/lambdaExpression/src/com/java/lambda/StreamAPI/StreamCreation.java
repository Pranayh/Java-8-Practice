package com.java.lambda.StreamAPI;

import java.util.*;
import java.util.stream.Stream;

public class StreamCreation {

    public static void main(String[] args) {


        //Create Stream
        Stream<String> stream= Stream.of("a","b","c");
        stream.forEach(System.out::println);


        //Create Stream form sources like List, Set etc.

        System.out.println("For List");
        List<String> list1= Arrays.asList("x","y","z","y");
        Stream stream1= list1.stream();
        stream1.forEach(System.out::println);

        System.out.println("For Set");  // set always store unique elements
        Set<String> hashset= new HashSet<>(list1);
        Stream stream2 = hashset.stream();
        stream2.forEach(System.out::println);

        System.out.println("for Array");

        String[] strArray= {"p","q","r"};
        Stream stream3= Arrays.stream(strArray);   // here we have pass array as argument
        stream3.forEach(System.out::println);





    }
}
