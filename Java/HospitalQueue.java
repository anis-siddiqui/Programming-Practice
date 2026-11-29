import java.util.PriorityQueue;

class Patient{
    String name;
    int priority;
    Patient(String name,int priority){
        this.name = name;
        this.priority = priority;
    }
}


public class HospitalQueue{
    public static void main(String[] args) {
        PriorityQueue<Patient> p = new PriorityQueue<>(
            (p1, p2) -> Integer.compare(p1.priority, p2.priority)
        );
        Patient p1 = new Patient("Anis", 1);
        Patient p2 = new Patient("Raees", 3);
        Patient p3 = new Patient("Ram", 2);
        Patient p4 = new Patient("Aayush", 2);
        Patient p5 = new Patient("Nilesh",1);
        p.add(p1);
        p.add(p2);
        p.add(p3);
        p.add(p4);
        p.add(p5);

        while (!p.isEmpty()) {
            Patient current = p.poll();
            System.out.println(current.name);
        }

    }
}