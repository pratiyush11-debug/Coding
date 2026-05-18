//remove all the occurance of 'a' from the string 'pratiyush';

import java.util.Scanner;

public class string {
    public static void main(String[] args) {
        String ans=" ";
        Scanner sc = new Scanner(System.in);//iterative method 
        String s=sc.nextLine();
        int n=s.length();

        for(int i=0;i<n;i++ ){
            if(s.charAt(i)!='a'){
                ans=ans+s.charAt(i);
            }
        }
        System.out.println(ans);

    }
    
}
