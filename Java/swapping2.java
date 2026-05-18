 // swapping using sum and difference ,method.
 public class swapping2 {
    static void swap(int a,int b){
         a=3;
         b=9;
         System.out.println("before swapping a is: " + a);
         System.out.println("before swapping b is: " + b);
         a=a+b;
         b=a-b;
         a=a-b;
          System.out.println("after swapping a is: " + a);
          System.out.println("after swapping b is: " + b);

    }
    public static void main(String[] args) {
       int a=3;int b=9;
       swap(a,b);
    }
    
}
