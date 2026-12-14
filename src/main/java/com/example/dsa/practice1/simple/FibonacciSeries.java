package com.example.dsa.practice1.simple;

import java.util.LinkedList;
import java.util.List;

public class FibonacciSeries {

    public static void main(String[] args) {
        check(fibonacci(0) == 0, "F(0)");
        check(fibonacci(1) == 1, "F(1)");
        check(fibonacci(2) == 1, "F(2)");
        check(fibonacci(7) == 13, "F(7)");

        check(fibonacciSeries(0).equals(List.of(0)), "series through F(0)");
        check(fibonacciSeries(1).equals(List.of(0, 1)), "series through F(1)");
        check(fibonacciSeries(6).equals(List.of(0, 1, 1, 2, 3, 5, 8)),
                "series through F(6)");

        expectIllegalArgument(() -> fibonacci(-1));
        expectIllegalArgument(() -> fibonacciSeries(-1));

        System.out.println("All Fibonacci test cases passed.");
    }

    private static void check(boolean condition, String testCase) {
        if (!condition) {
            throw new AssertionError("Failed test case: " + testCase);
        }
    }

    private static void expectIllegalArgument(Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError("Expected IllegalArgumentException");
    }

    private static int fibonacci(int n) {
        if (n < 0){
            throw new IllegalArgumentException("n should be greater than 0");
        }
        int prev = 0, curr = 1;
        for (int i = 0; i< n; i++){
            int temp = prev;
            prev = curr;
            curr = temp + prev;
        }
        return prev;
    }
    private static List<Integer> fibonacciSeries(int n){
        if (n < 0){
            throw new IllegalArgumentException("n should be greater than 0");
        }
        List<Integer> result = new LinkedList<>();
        int prev = 0,  curr = 1;
        result.add(prev);
        for (int i = 0; i< n; i++){
            int temp = prev;
            prev = curr;
            curr = temp + prev;
            result.add(prev);
        }
        return result;
    }


}
