package Streams;

import java.util.List;

public class StreamFilterPractice {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(5, 12, 18, 7, 25, 30, 40, 9, 50, 12, 30);

        // Numbers greater than 10.
        System.out.println("Numbers greater than 10");
        numbers.stream()
            .filter(x -> x>10)
            .forEach(System.out::println);


        // Number Greater than 20 and even
        System.out.println("\nNumber Greater than 20 and even");
        numbers.stream()
            .filter(x -> x>10)
            .filter(x -> x%2==0)
            .forEach(System.out::println);
        

        // Starting 3 elements
        System.out.println("\nStarting 3 elements");
        numbers.stream()
            .limit(3)
            .forEach(System.out::println);
        

        // Removing Duplicate 
        System.out.println("\nRemoving Duplicate");
        numbers.stream()
            .distinct()
            .forEach(System.out::println);
        
        
        // Any Value is equal to 50
        System.out.println("\nAny Value is equal to 50");
        boolean ans = numbers.stream()
            .anyMatch(x->x==50);
        System.out.println(ans);
        
    }
}
