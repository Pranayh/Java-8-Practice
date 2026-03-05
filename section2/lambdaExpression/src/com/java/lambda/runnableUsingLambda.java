package com.java.lambda;

class ThreadDemo implements Runnable{

    @Override
    public void run() {
        System.out.println("Running..");
    }
}


public class runnableUsingLambda {

    public static void main(String[] args) {
        Thread t = new Thread(new ThreadDemo());
        t.start();

        // Using Lambda Expression
        Runnable runnable = () -> System.out.println("Running with Lambda");
        new Thread(runnable).start();

        // passing Parameter to the constructor

        new Thread( ()-> System.out.println("Running as passing parameter to the constructor")).start();
    }

}
