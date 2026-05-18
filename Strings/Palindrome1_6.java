import java.util.*;
public class Palindrome1_6 {
    public static void main(String[] args) {
        String str="abcdca";
        boolean flag =true;//palindrome
        int i=0;
        int j=str.length()-1;
        while(i<j){
            if(str.charAt(i)!=str.charAt(j)){
                flag=false;
                break;//preferable method 
            }
            i++;
            j--;

        }
        if(flag==true) System.out.println("Palindrome");
        else System.out.println("Not Palindrome");
    }
}
