import java.util.*;
public class stacklooppush_2 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        Stack<Integer> st=new Stack<>();
        System.out.println("enter size: ");
        int n=sc.nextInt();
        System.out.println("enter the no of element: ");
        for(int i=0;i<n;i++){
            int x=sc.nextInt();
            st.push(x);
        }
        System.out.println(st);
    }
}
