import java.util.*;
public class usingArray_6 {
    public static void main(String[] args) {
        
    
      Stack<Integer> st= new Stack<>();
    st.push(1);
    st.push(2);
    st.push(3);
    st.push(4);
    System.out.println(st);
     int n=st.size();
    int arr[]=new int[n];
    // int n=st.size();
    for(int i=n-1;i>=0;i--){
        int x=st.pop();
        arr[i]=x;

    }
    for(int i=0;i<n;i++){
        System.out.print(arr[i]+" ");
       // System.out.println(st);
        System.out.println(st.push(arr[i]));
    }
    System.out.println(st);
    // System.out.println(st.push(arr[i]));
    
}
}
