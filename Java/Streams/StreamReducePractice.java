package Streams;

import java.util.List;

public class StreamReducePractice{
    public static void main(String[] args) {
        List<Integer> numbers = List.of(10, 20, 30, 40, 50);


        // Calculate the sum of all numbers using reduce().
        System.out.println("Calculate the sum of all numbers");
        int sum = numbers.stream()
                    .reduce(0,(a,b) -> a+b);
        System.out.println("Sum: "+sum);


        // Calculate the multiplication of all numbers using reduce().
        System.out.println("Calculate the multiplication of all numbers");
        int mul = numbers.stream()
                    .reduce(1,(a,b) -> a*b);
        System.out.println("Multiplication: " + mul);


        // Find the maximum number using reduce().
        System.out.println("Find the maximum number");
        int max = numbers.stream()
                    .reduce(Integer.MIN_VALUE,(a,b) -> a>b? a : b);
        System.out.println("Maximum: " + max);


        // Find the minimum number using reduce().
        System.out.println("Find the minimum number");
        int min = numbers.stream()
                    .reduce(Integer.MAX_VALUE,(a,b) -> a<b? a : b);
        System.out.println("Minimum: " + min);



        // Calculate the average of all numbers using Streams.
        System.out.println("Calculate the average of all numbers");
        double avg = numbers.stream()
                        .mapToInt(Integer::intValue)
                        .average()
                        .orElse(0.0);
        System.out.println("Average: " + avg);

    }
}