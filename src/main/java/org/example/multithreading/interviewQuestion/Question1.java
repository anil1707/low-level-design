package org.example.multithreading.interviewQuestion;

public class Question1 {
    public synchronized void method1(){
        System.out.println(Thread.currentThread().getName() + " method1 started ");

        try{
            Thread.sleep(2000);
        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }

        System.out.println(Thread.currentThread().getName() + " method 1 completed");
    }

    public synchronized void method2(){
        System.out.println(Thread.currentThread().getName() + " method 2 started");
    }
}

  class Main{
     public static void main(String[] args) {
         Question1 obj = new Question1();
         Thread t1 = new Thread(() -> obj.method1(), "Thread-1");
         Thread t2 = new Thread(() -> obj.method2(), "Thread-2");

         t1.start();
         t2.start();
     }
}
