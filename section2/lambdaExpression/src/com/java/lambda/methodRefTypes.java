package com.java.lambda;

import java.util.function.BiFunction;
import java.util.function.Function;

public class methodRefTypes {

    public static int addition(int a, int b)
    {
        return a+b;
    }


    public static void main(String[] args) {

        // Static method reference

        // Lambda type
        Function<Integer,Double> function = (input) -> Math.sqrt(input);
        System.out.println(function.apply(4));

        // Using Method ref
        Function<Integer,Double> function1 = Math::sqrt;
        System.out.println(function1.apply(4));

        // Using Lambda
        BiFunction<Integer,Integer,Integer> function2= (a,b)-> methodRefTypes.addition(a,b);
        System.out.println(function2.apply(2,2));

        //Using Method Ref
        BiFunction<Integer,Integer,Integer> function3= methodRefTypes::addition;
        System.out.println(function3.apply(2,2));
    }
}
