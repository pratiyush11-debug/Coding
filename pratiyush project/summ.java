import java.util.Scanner;
 public class summ {
    
    public static void main(String[] args) { 
        int ans=sum1();
        System.out.println("the sum is:" +ans);
        
    }
    static int sum1(){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter no 1:");
        int num1=sc.nextInt();
         System.out.println("enter no 2:");
         int num2=sc.nextInt();
        int sum=num1+num2;
         return sum;


    }
}
