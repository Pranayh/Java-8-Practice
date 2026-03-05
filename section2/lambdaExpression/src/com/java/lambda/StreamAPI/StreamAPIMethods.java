package com.java.lambda.StreamAPI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class StreamAPIMethods {

    public static void main(String[] args) {

        List<Integer> nums= Arrays.asList(4,3,7,8,2);

        // print max element in the list using Stream API

        // Max method return Optional value , so that we have to catch it, if not it will throw error
        nums.stream().max(Comparator.comparing(Integer::valueOf)).ifPresent(System.out::println);


        // print min element : Min method same as Max

        nums.stream().min(Comparator.comparing(Integer::valueOf)).ifPresent(System.out::println);


        // Count Method

        System.out.println(nums.stream().count());




    }
}
