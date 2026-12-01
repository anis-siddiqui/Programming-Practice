package Streams;

import java.util.Comparator;
import java.util.List;

public class StreamSortedPractice {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(45, 12, 89, 23, 67, 10, 34);


        // Sort all numbers in ascending order using sorted().
        System.out.println("Sort all numbers in ascending order");
        numbers.stream()
            .sorted()
            .forEach(System.out::println);
            
        // Sort all numbers in descending order using sorted() and Comparator.reverseOrder().
        System.out.println("\nSort all numbers in descending order");
        numbers.stream()
            .sorted(Comparator.reverseOrder())
            .forEach(System.out::println);
        
        // Find the smallest number using min().
        System.out.println("\nFind the smallest number");
        int min = numbers.stream().min(Integer::compareTo).get();
        System.out.println(min);
        
        
        // Find the largest number using max().
        System.out.println("\nFind the largest number");
        int max = numbers.stream().max(Integer::compareTo).get();
        System.out.println(max);


        // Print the first element after sorting in ascending order.
        System.out.println("\nPrint the first element after sorting in ascending order.");
        numbers.stream()
            .sorted()
            .limit(1)
            .forEach(System.out::println);
    }
}
