package com.java.lambda;

import java.time.LocalDateTime;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class functionalInterfaceFunctions {

    public static void main(String[] args) {

        // Function<T, R> : It is used to accept one input and return one output, have apply() method only

        Function<String, Integer> function = (s) -> (s.length());
        System.out.println(function.apply("Pranay"));


        // Consumer<T> : It is used to accept  input only and nothing return, having accept method

        Consumer<String> consumer= (s1) -> System.out.println(s1);
        consumer.accept("Haramwar");


        // Supplier<R> : It is only return output and accept nothing

        Supplier<LocalDateTime> stringSupplier = () -> LocalDateTime.now();
        System.out.println(stringSupplier.get());

    }
}
