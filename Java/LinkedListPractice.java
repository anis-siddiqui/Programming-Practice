import java.util.List;
import java.util.LinkedList;
import java.util.Iterator;

public class LinkedListPractice {
    public static void main(String[] args) {
        LinkedList<Integer> ls = new LinkedList<>(List.of(2,4,6,8,10));
        ls.addFirst(20);
        ls.addLast(30);
        System.out.println(ls.getFirst());
        System.out.println(ls.getLast());
        ls.removeFirst();
        ls.removeLast();
        ls.set(2,5);
        System.out.println("List");
        Iterator<Integer> it = ls.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
        System.out.println("Reverse");
        Iterator<Integer> it2 = ls.descendingIterator();
        while (it2.hasNext()) {
            System.out.println(it2.next());
        }
    }
}
