// class Pair<K,V>{
//     K key;
//     V value;
//     Pair(K key, V value){
//         this.key = key;
//         this.value = value;
//     }
//     void displayElement(){
//         System.out.println("Key: " + this.key + " Value: " + this.value);
//     }
// }

class Printer{
    public <T> void printArray(T[] arr){
        for(T e: arr){
            System.out.println(e);
        }
    }
}

public class Generics{
    public static void main(String[] args) {
        // // Pair Class
        // Pair<Integer,String> p = new Pair<>(101,"Anis");
        // p.displayElement();

        // Printer Class
        Integer[] arr  = {1,2,3,4,5}; 
        String[] names = {"Anis", "Rahul", "Aman"};

        Printer printer = new Printer();
        printer.printArray(names);
        printer.printArray(arr);

    }
}