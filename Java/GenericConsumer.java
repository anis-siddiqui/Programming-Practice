import java.util.*;
class NumberConsumer{
    public static void addNumbers(List<? super Integer> l){
        l.add(12);
        l.add(14);
        l.add(17);
    }
}
public class GenericConsumer {
    public static void main(String[] args) {
        
    }
}
