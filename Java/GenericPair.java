class Pair<K,V>{
    private K key;
    private V value;
    Pair(K key,V value){
        this.key = key;
        this.value = value;
    }
    public K getKey() {
        return key;
    }
    public void setKey(K key) {
        this.key = key;
    }
    public V getValue() {
        return value;
    }
    public void setValue(V value) {
        this.value = value;
    }
    public void display(){
        System.out.println("Key = " + this.key + ", Value = " + this.value);
    }
}
public class GenericPair {
    public static void main(String[] args) {
        Pair<Integer, String> p1 =new Pair<>(101, "Anis");
        p1.display();
        Pair<String, Double> p2 = new Pair<>("Price", 99.50);
        p2.display();
    }
}
