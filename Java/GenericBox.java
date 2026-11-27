class Box <T>{
    private T value;
    Box(T value){
        this.value = value;
    }
    public T getValue() {
        return value;
    }
    public void setValue(T value) {
        this.value = value;
    }

}
public class GenericBox {
    public static void main(String[] args) {
        Box<Integer> intBox = new Box<>(1000);
        Box<String> strBox = new Box<>("Anis");
        System.out.println(intBox.getValue());
        System.out.println(strBox.getValue());
        intBox.setValue(10002);
        strBox.setValue("Hello");
        System.out.println(intBox.getValue());
        System.out.println(strBox.getValue());

    }
}
