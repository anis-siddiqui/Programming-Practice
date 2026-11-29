import java.util.HashMap;
import java.util.Map;
public class StudentMarksMap {
    public static void main(String[] args) {
        HashMap<String, Integer> mp = new HashMap<>();
        mp.put("Anis",67);
        mp.put("Ram",45);
        mp.put("Raees",73);
        mp.put("Krishna",84);
        mp.put("Aaditya",65);
        mp.put("Aaditya",95);
        System.out.println(mp.get("Aaditya"));
        System.out.println(mp.containsKey("Anis"));
        for(Map.Entry<String, Integer> entry : mp.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        System.out.println(mp.containsValue(90));
        System.out.println(mp.containsValue(95));
        mp.remove("Anis");
        for(Map.Entry<String, Integer> entry : mp.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
