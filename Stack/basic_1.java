import java.util.*;
public class basic_1{
    public static void main(String[] args) {
        Stack<Integer> st= new Stack<>();
        st.push(1);
        st.push(32);
        System.out.println(st);
        System.out.println(st.isEmpty());
        System.out.println(st.size());
        st.pop();
        System.out.println(st);
        System.out.println(st.peek());
        

    }
}