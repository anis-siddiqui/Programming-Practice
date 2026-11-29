import java.util.*;

public class StudentList {
    public static void main(String[] args) {
        List<String> students = new ArrayList<>(List.of("Anis","Raees","Ram","Aryan","Aayush"));
        int i = 1;
        for(String student: students){
            System.out.println(i + ". " + student);
            i++;
        }
        students.add(2,"Nilesh");
        students.set(4,"Mahesh");
        students.remove("Anis");
        System.out.println(students.contains("Raees"));
        System.out.println(students.size());
        i=1;
        for(String student: students){
            System.out.println(i + ". " + student);
            i++;
        }
    }
}
