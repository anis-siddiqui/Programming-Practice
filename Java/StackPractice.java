import java.util.Scanner;
import java.util.Stack;

public class StackPractice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> st = new Stack<>();
        System.out.println("Enter Elements: ");
        for(int i=1; i<6; i++){
            int n = sc.nextInt();
            st.push(n);
        }
        
        System.out.println(st.peek());
        System.out.println("Enter element for search: ");
        int ele = sc.nextInt();
        System.out.println(st.search(ele));
        System.out.println(st.pop());
        System.out.println(st);
        System.out.println(st.isEmpty());
        sc.close();
    }
}
