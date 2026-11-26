package org.example.machineCoding.RateLimiter;

public class Main {
    public static void main(String[] args) {
        RateLimiter limiter = new RateLimiter(3, 10000);

        System.out.println(limiter.allowRequest("A", 1000));  // true
        System.out.println(limiter.allowRequest("A", 2000));  // true
        System.out.println(limiter.allowRequest("A", 3000));  // true
        System.out.println(limiter.allowRequest("A", 4000));  // false

        System.out.println(limiter.allowRequest("B", 4000));  // true

        System.out.println(limiter.allowRequest("A", 11000)); // true
        System.out.println(limiter.allowRequest("A", 12000)); // true
    }
}
