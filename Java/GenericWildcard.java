import java.util.*;

class NumberUtils{
    public static void printNumbers(List<? extends Number> l){
        for(Number num: l){
            System.out.println(num);
        }
    }

    public static double sumNumbers(List<? extends Number> l){
        double sum = 0.0;
        for(Number num: l){
            sum = sum + num.doubleValue();        }
        return sum;
    }

}

public class GenericWildcard {
    public static void main(String[] args) {
        ArrayList<Integer> l1 = new ArrayList<>(List.of(1,3,2,45,65,3,2,33,45));
        List<Double> l2 = List.of(2.5, 3.5, 4.5);
        List<Float> l3 = List.of(1.5f, 2.5f, 3.5f);
        NumberUtils.printNumbers(l1);
        System.out.println(NumberUtils.sumNumbers(l1));
        NumberUtils.printNumbers(l2);
        System.out.println(NumberUtils.sumNumbers(l2));
        NumberUtils.printNumbers(l3);
        System.out.println(NumberUtils.sumNumbers(l3));
    }
}
