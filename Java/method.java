import java.util.Scanner;


public class method {
     static class sum{
     int add(int a,int b){
        int  ans=a+b;
        return ans;
    }}
    public static void main(String[] args) {
        sum s = new sum();
    
    Scanner sc = new Scanner(System.in);
    int a = sc.nextInt();
    int b=sc.nextInt();
    
    int ans=s.add(a,b);
    System.out.println(ans);

    
}
}