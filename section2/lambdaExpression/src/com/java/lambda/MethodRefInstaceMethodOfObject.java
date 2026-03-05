package com.java.lambda;

@FunctionalInterface
interface PrintValue{
    void printString(String s);
}


public class MethodRefInstaceMethodOfObject {


    public void display(String s1)
    {
        System.out.println(s1.toUpperCase());
    }


    public static void main(String[] args) {

        // Method Ref of instance method of object


        MethodRefInstaceMethodOfObject methodRefInstaceMethodOfObject= new MethodRefInstaceMethodOfObject();

        // using Lambda
        PrintValue printValue = (s1) -> methodRefInstaceMethodOfObject.display(s1);
        printValue.printString("pranay");

        // using method ref
        PrintValue printValue1= methodRefInstaceMethodOfObject::display;
        printValue.printString("pranayH");
    }
}
