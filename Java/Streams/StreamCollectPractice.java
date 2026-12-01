package Streams;

import java.util.*;
import java.util.stream.Collectors;

public class StreamCollectPractice {
    public static void main(String[] args) {

        List<String> names = List.of("Anis", "Rahul", "Aman", "Rahul", "Sachin");

        // Q1. Collect all names into a new List using Collectors.toList().
        List<String> names2 = names.stream()
                                .collect(Collectors.toList());
        System.out.println(names2);
        
        
        // Q2. Convert all names to uppercase and collect them into a new List.
        List<String> upper = names.stream()
        .map(x -> x.toUpperCase())
        .collect(Collectors.toList());
        System.out.println(upper);
        
        
        // Q3. Collect all names into a Set to remove duplicate names.
        Set<String> unique = names.stream()
                                .collect(Collectors.toSet());
        System.out.println(unique);
        
    }
}