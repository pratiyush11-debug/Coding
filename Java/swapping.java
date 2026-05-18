//using tempaorary variable
public class swapping {
    static void swap(int a,int b){
        a=3;
        b=9;
        System.out.println("original value: " + a);
         System.out.println("original value: " + b);
         int temp=a;
         a=b;
         b=temp;
         System.out.println("after swapping: " +a);
         System.out.println("afater swapping : " +b);
    }
    public static void main(String[] args) {
        int a=3;int b=9;
        swap(a,b);
    }
    
}
