import java.util.*;
public class reverseStackUsingRecursion_9 {
    public static void PushAtBottom(Stack<Integer> st,int x){
        if(st.size()==0){
            st.push(x);
            return;

        }
        int top=st.pop();
        PushAtBottom(st, x);
        st.push(top);


    }
    public static void ReverseStack(Stack<Integer> st){
        if(st.size()==1) return;
        int top=st.pop();
        ReverseStack(st);
        PushAtBottom(st, top);
        //System.out.println(top);
    }
    public static void main(String[] args) {
        Stack<Integer>st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        System.out.println(st);
    ReverseStack(st);
    System.out.println(st);
        

    }
    
}
