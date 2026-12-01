package Streams;

import java.util.*;
import java.util.stream.*;

public class StreamMapPractice {
    public static void main(String[] args) {
        List<String> names = List.of("anis", "rahul", "aman", "rohit", "sachin");


        // Convert all names into uppercase using map().
        System.out.println("Uppercase name");
        names.stream()
            .map(x -> x.toUpperCase())
            .forEach(System.out::println);

        // Print the length of each name.
        System.out.println("\nLength of each name");
        names.stream()
            .map(x->x.length())
            .forEach(System.out::println);
            
            
        // Add "Hello " before every name.
        System.out.println("\nAdd \"Hello \" before every name.");
        names.stream()        
            .map(x -> "Hello ".concat(x))
            .forEach(System.out::println);


        // Filter and print names whose length is greater than 4.
        System.out.println("\nFilter and print names whose length is greater than 4.");
        names.stream()
            .filter(x -> x.length()>4)
            .forEach(System.out::println);
        
        // Convert all names into uppercase and collect the results into a new List.
        System.out.println("\nConvert all names into uppercase and collect the results into a new List.");
        List<String> ans = names.stream()
                            .map(x -> x.toUpperCase())
                            .collect(Collectors.toList());
        System.out.println(ans);


    }
}
