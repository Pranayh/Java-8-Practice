package com.java.lambda;

import java.util.function.Supplier;

public class Person {
    private String name;

    public Person(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public static void main(String[] args) {
        Person person = new Person("John");
        Supplier<String> supplier = person::getName;
        String name = supplier.get();
        System.out.println(name);

        // Using Lambda
        Supplier<String> s2= () -> person.getName();
        System.out.println(s2.get());
    }
}
