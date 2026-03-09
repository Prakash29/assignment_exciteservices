package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        RateLimiter limiter = new RateLimiter(3, 10);

        System.out.println(limiter.allowRequest("A", 1));
        System.out.println(limiter.allowRequest("A", 2));
        System.out.println(limiter.allowRequest("A", 3));
        System.out.println(limiter.allowRequest("A", 9));
        System.out.println(limiter.allowRequest("A", 12));
    }
}