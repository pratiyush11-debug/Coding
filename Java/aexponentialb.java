// find a raise to power b 
import java.util.Scanner;
public class aexponentialb {
    static int  exponent(int a,int b){
        int ans=1;

        for(int i=0;i<b;i++){
            ans=ans*a;
            
        }
        //
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a=10;
        int b=3;
       System.out.println( exponent(a, b));
        
  
    //     int a=sc.nextInt();
    //     int b= sc.nextInt();//b time loop chalana hai
    //     int ans=1;
    //     for(int i=1;i<=b;i++){
    //         ans= ans*a;
    //     }
    //     System.out.println("the ans is: " + ans);
    // }
    
}}
