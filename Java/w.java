import java.util.HashMap;
import java.util.TreeMap;
public class w {
    public static void main(String[] args) {
        HashMap<String,Integer> f=new HashMap<>();
        f.put("Banana",4);
        f.put("apple",3);
        f.put("mango",4);
        f.put("guava",4);
        f.put("Banana",4);
        System.out.println(f);
        TreeMap<String,Integer> o=new TreeMap<>(f);
        System.out.println(o);


    }
}
