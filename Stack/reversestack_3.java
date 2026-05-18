import java.util.*;
public class reversestack_3 {
    public static void main(String[] args) {
        Stack<Integer> st= new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        System.out.println(st);
        // Collections.reverse(st);//y using Collections we can reverse the statck directly
        // System.out.println(st);
        // 
        
        // System.out.println(gt);
        // System.out.println("after poping the st is: "+ st);
        Stack<Integer> gt= new Stack<>();
        while(st.size()>0){
            int a=st.peek();
            gt.push(a);
            st.pop();
        }
        System.out.println(gt);

        

    }
}
