import java.util.Stack;

public class pushAtBottomUsingRecursion_8 {
    public static void pushAtBottom(Stack<Integer> st){
        if (st.size()==0){
            st.push(5);
            return;
        }
        int top=st.pop();
        System.out.print(top +" ");
        pushAtBottom(st);
        st.push(top);
        System.out.println(st);

    }
    public static void main(String[] args) {
         Stack<Integer> st= new Stack<>();
    st.push(1);
    st.push(2);
    st.push(3);
    st.push(4);
    System.out.println(st);
    pushAtBottom(st);
    }
    
}
