
import java.util.*;
public class InsertionInStack_5 {
    public static void main(String[] args) {
         Stack<Integer> st= new Stack<>();
    st.push(1);
    st.push(2);
    st.push(3);
    st.push(4);
    System.out.println(st);
    Stack<Integer> gt=new Stack<>();
    while(st.size()>1){
        gt.push(st.pop());


    }
    st.push(7);
    while(gt.size()>0){
        st.push(gt.pop());
    }
    System.out.println("after insertion st is: "+st);
    }
    
}
