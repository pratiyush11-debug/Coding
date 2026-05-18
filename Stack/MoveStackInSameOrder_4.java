// by using three stack we can move stack in same order
import java.util.*;
public class MoveStackInSameOrder_4 {
    public static void main(String[] args) {
        
    
    Stack<Integer> st= new Stack<>();
    st.push(1);
    st.push(2);
    st.push(3);
    st.push(4);
    System.out.println(st);
    Stack<Integer> st1=new Stack<>();
    while(st.size()>0){

    
    st1.push(st.pop());
    }
    System.out.println(st1);
    Stack<Integer> st2=new Stack<>();
    while(st1.size()>0){
    int x=st1.peek();
    st2.push(x);
    st1.pop();
    }
    System.out.println(st2);
    // for pushing the reverse order of element in the same stack
    // while(st2.size()>0){
    //     st.push(st2.pop());
    // }
    // System.out.println(st);
    
    


    
}}
