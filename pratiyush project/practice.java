// import java.util.Scanner;
// public class practice {
//      public static void main(String[] args) {
//         Scanner sc =new Scanner(System.in);
//         char ch=sc.next().trim().charAt(0);
//         if (ch>='a' && ch<='z'){
//             System.out.println("lower case");
//         }
//         else
//         {
//             System.out.println("upper case");
//         }
    
//      }}

import java.util.Scanner;
public class practice{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int a=0;
        int b=1;
        int count=2;
        while(count<=n){
            int temp=b;
            b=b+a;
            a=temp;
            count++;
            
        }
        System.out.println(b);

    }
}