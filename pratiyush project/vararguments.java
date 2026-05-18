import java.util.Arrays;

public class vararguments {
    public static void main(String[] args) {
        func("ooa teri maa ki chut padhai karna jake bakchodi kya pel rha hai");
    }
    static void func(String...k){
        System.out.println(Arrays.toString(k));
    }
}
