import java.util.Scanner;
public class ternary {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("give input: ");
        int num=sc.nextInt();
        String ans;
        ans=(num%2==0)?"even":"odd";
        System.out.println(ans);



    }
    
}
