// given series 1-2+3-4...
import java.util.Scanner;

public class sumofnnumberes {
    static int  sum(int n){
        if(n==0){
            return 0;
        }
        if(n%2==0){
            return sum(n-1)-n;
        }
        if(n%2!=0){
            return sum(n-1)+n;

        }return sum(n);
        

        
       
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(sum(n));
    }
    
}
