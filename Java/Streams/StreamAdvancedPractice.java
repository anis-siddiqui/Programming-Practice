package Streams;

import java.util.*;
import java.util.stream.Collectors;

class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return name + " - " + marks;
    }
}

public class StreamAdvancedPractice {
    public static void main(String[] args) {

        List<Student> students = List.of(
            new Student("Anis", 85),
            new Student("Rahul", 65),
            new Student("Aman", 92),
            new Student("Rohit", 45),
            new Student("Sachin", 78)
        );

        // Q1. Print all students who scored more than 70 marks.
        students.stream()   
            .filter(x -> x.marks>70)
            .forEach(System.out::println);


        // Q2. Collect the names of students who scored more than 80 marks into a List.
        List<String> s1 = students.stream()
                            .filter(x -> x.marks>80)
                            .map(x -> x.name)
                            .collect(Collectors.toList());
        System.out.println(s1);


        // Q3. Sort all students by marks in descending order and print them.
        students.stream()
            .sorted((a,b) -> b.marks-a.marks)
            .forEach(System.out::println);



        // Q4. Find the student who scored the highest marks.
        Student topper = students.stream()
            .max(Comparator.comparingInt(t -> t.marks))
            .orElse(null);
        System.out.println(topper);


        // Q5. Calculate the average marks of all students.
        double avg = students.stream()
                        .mapToInt(s -> s.marks)
                        .average()
                        .orElse(0.0);
        System.out.println(avg);

    }
}