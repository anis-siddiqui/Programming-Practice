class NumberContainer<T extends Number>{
    private T value;
    NumberContainer(T value){
        this.value = value;
    }
    public T getValue() {
        return value;
    }
    public void setValue(T value) {
        this.value = value;
    }
    public void display(){
        System.out.println(this.value);
    }
    public double doubleValue() {
        return value.doubleValue();
    }
}
public class GenericNumberContainer {
    public static void main(String[] args) {
        NumberContainer<Integer> val1 = new NumberContainer<>(100);
        NumberContainer<Double> val2 = new NumberContainer<>(100.2);
        val1.display();
        val2.display();
    }
}
