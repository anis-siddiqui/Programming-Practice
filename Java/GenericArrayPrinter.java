class ArrayPrinter{
    public static <T> void printArray(T[] arr){
        System.out.println("Array");
        for(T val: arr){
            System.out.println(val);
        }
    }
}
public class GenericArrayPrinter {
    public static void main(String[] args) {
        Integer[] arri = {2,3,4,1,4,5};
        String[] arrs = {"Anis", "Ram", "Raj", "Aayush"};
        ArrayPrinter.printArray(arri);
        ArrayPrinter.printArray(arrs);
    }
}
