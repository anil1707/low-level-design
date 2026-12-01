package org.example.multithreading.interviewQuestion;

public class Question2 {
    public synchronized void method1(){
        System.out.println(Thread.currentThread().getName() + " method 1 started");

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }

        System.out.println(Thread.currentThread().getName() + " method 2 completed");
    }

    public synchronized static void method2(){
        System.out.println(Thread.currentThread().getName() + " method 2 completed");
    }
}

class Main1 {
    public static void main(String[] args) {
        Question2 obj = new Question2();

        Thread t1 = new Thread(() -> obj.method1());
        Thread t2 = new Thread(() -> obj.method2());
        t1.start();
        t2.start();
    }



}
