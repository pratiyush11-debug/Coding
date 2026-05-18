import java.util.Stack;

public class DisplayStackUsingRecursion_7 {
    public static void displayReverse(Stack<Integer> st){
        if(st.size()==0)return;
        int top=st.pop();
        System.out.print(top + " ");
        displayReverse(st);
        st.push(top);
        // System.out.println(st);
    }
    public static void displayAcending(Stack<Integer> st ){
         if(st.size()==0)return;
        int top=st.pop();
        displayAcending(st);
        System.out.println(top + " ");
        st.push(top);
        


    }
    public static void main(String[] args) {
           Stack<Integer> st= new Stack<>();
    st.push(1);
    st.push(2);
    st.push(3);
    st.push(4);
    System.out.println(st);
    displayReverse(st);
    displayAcending(st);
    }
    
}
