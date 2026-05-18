import java.util.Scanner;

public class sumofdigit {
    static int sum(int n){
        if(n>=0&&n<=9){
            return n;

        }
        
        //int lastdigit=n%10;

        int sumofdigit=sum(n/10);
        int lastdigit=n%10;
        int ans=sumofdigit+lastdigit;
        return ans;
        

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(sum(n));
        
    }
    
}
