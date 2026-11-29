import java.util.*;
public class ArrayDequePractice {
    public static void main(String[] args) {
        ArrayDeque<Integer> a = new ArrayDeque<>();
        a.addLast(12);
        a.addLast(14);
        a.addFirst(11);
        a.addFirst(13);
        System.out.println(a);
        a.removeLast();
        a.removeFirst();
        System.out.println(a);
        System.out.println(a.peekFirst());
        System.out.println(a.peekLast());
        System.out.println(a.isEmpty());
        ArrayDeque<Integer> b = new ArrayDeque<>();
        b.push(22);
        b.push(42);
        b.push(26);
        b.push(12);
        b.push(21);
        b.pop();
        b.pop();
        System.out.println(b);
        ArrayDeque<Integer> c = new ArrayDeque<>();
        c.offer(22);
        c.offer(42);
        c.offer(26);
        c.offer(12);
        c.offer(21);
        c.poll();
        c.poll();
        System.out.println(c);
        
        
        
        // Palindrome
        ArrayDeque<Integer> p = new ArrayDeque<>();
        p.addFirst(11);
        p.addFirst(12);
        p.addFirst(13);
        p.addFirst(12);
        p.addFirst(11);
        System.out.println(palindrome(p));
        System.out.println(palindrome(a));
        System.out.println(palindrome(b));
        System.out.println(palindrome(c));
        ArrayDeque<Character> deque = new ArrayDeque<>();
        deque.addLast('M');
        deque.addLast('A');
        deque.addLast('D');
        deque.addLast('A');
        deque.addLast('M');
        System.out.println(palindrome(deque));
        

    }

    static <T> boolean palindrome(ArrayDeque<T> a) {
        ArrayDeque<T> temp = new ArrayDeque<>(a);

        while (temp.size() > 1) {
            T x = temp.removeFirst();
            T y = temp.removeLast();

            if (!Objects.equals(x, y)) {
                return false;
            }
        }

        return true;
    }
}
