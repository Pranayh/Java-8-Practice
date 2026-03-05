package com.java.lambda;

@FunctionalInterface
interface shape{
    void draw();
}

@FunctionalInterface
interface cal{
    int calculate(int a, int b);
}

//class Reactagle implements shape{
//
//    @Override
//    public void draw() {
//        System.out.printf("Draw Reactagle");
//    }
//}

public class lambdaExample {

    public static void main(String[] args) {

        shape Reactagle = () -> System.out.println("Draw Reactagle");
        shape Circle = () -> System.out.printf("Draw Cirle");
        Reactagle.draw();
        Circle.draw();

        cal add = (a,b) -> (a+b);
        cal sub = (a,b) -> (a-b);

        int x= add.calculate(2,1);
        System.out.println(x);
        System.out.println(sub.calculate(5,2));


    }



}
