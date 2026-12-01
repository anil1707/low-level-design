package org.example.multithreading.interviewQuestion;

public class Question3 {
    public synchronized void method1(Question3 obj){
        System.out.println(Thread.currentThread().getName() + " method 1 started");

        obj.method2();

        System.out.println(Thread.currentThread().getName() + " method 2 completed");
    }

    public synchronized void method2(){
        System.out.println("Method 2 started");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Method 2 completed");
    }
}

class Main3 {
    public static void main(String[] args) {
        Question3 obj = new Question3();
        Thread t1 = new Thread(() -> obj.method1(obj));
        Thread t2 = new Thread(() -> obj.method2());

        t1.start();
        t2.start();
    }
}
