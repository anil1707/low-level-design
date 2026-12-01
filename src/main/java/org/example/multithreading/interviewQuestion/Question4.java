package org.example.multithreading.interviewQuestion;

public class Question4 {
    public synchronized void method1(Question4 obj) {

        System.out.println(
                Thread.currentThread().getName() + " method1"
        );

        obj.method2();
    }

    public synchronized void method2() {

        System.out.println(
                Thread.currentThread().getName() + " method2"
        );
    }
}

class Main4 {
    public static void main(String[] args) {
        Question4 obj1 = new Question4();
        Question4 obj2 = new Question4();

        Thread t1 = new Thread(() -> obj1.method1(obj2), "T1");

        Thread t2 = new Thread(() -> obj2.method1(obj1), "T2");

        t1.start();
        t2.start();
    }
}
