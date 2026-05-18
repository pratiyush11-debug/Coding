import java.net.SocketTimeoutException;
import java.util.Scanner;

public class fibonacci {
    static int  fibo(int n){
        if( n==0){
           return 0;
        }
        if(n==1){
            return 1;
        }
        return fibo(n-1)+fibo(n-2);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println("the nth no is : ");
        System.out.println(fibo(n));
        System.out.println("all fibonacci no upto nth term");
        for(int i=0;i<=n;i++){
            System.out.println(fibo(i));
        }
    }
}
