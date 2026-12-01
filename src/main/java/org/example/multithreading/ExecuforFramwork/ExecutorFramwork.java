package org.example.multithreading.ExecuforFramwork;

import java.util.concurrent.*;

public class ExecutorFramwork {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(4);

        Future<?> f1 = executor.submit(() -> System.out.println("hi"));

        try{
            System.out.println(f1.get());
        } catch (Exception e){
            System.out.println("inside catch");
            System.out.println(e.getMessage());
        } finally {
            executor.shutdown();
        }
    }

}
