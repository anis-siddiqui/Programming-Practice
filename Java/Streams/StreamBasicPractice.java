package Streams;

import java.util.List;

public class StreamBasicPractice {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(10, 15, 20, 25, 30, 35, 40);
        // All Elements
        System.out.println("Printing Numbers");
        numbers.stream()
            .forEach(System.out::println);

        // Even Numbers
        System.out.println("\nEven Numbers");
        numbers.stream()
            .filter(x->x%2==0)
            .forEach(System.out::println);


        // Odd Numbers
        System.out.println("\nOdd Numbers");
        numbers.stream()
            .filter(x-> x%2==1)
            .forEach(System.out::println);
        
        // Count
        System.out.println("\nCount Numbers");
        long count = numbers.stream().count();
        System.out.println("Count: " + count);
            

        //Sum 
        System.out.println("\nSum of Numbers");
        int sum = numbers.stream()
            .reduce(0,(a,b) -> a+b);
        System.out.println("Sum: " + sum);
            
    }
}
