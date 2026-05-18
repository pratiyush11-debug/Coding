import java.util.*;
public class Palindrome_5 {
    public static void main(String[] args) {
        String str="abcdcba";
        StringBuilder gtr=new StringBuilder(str);
        gtr.reverse();
        String str1=gtr+"";// yeh kese possible hai?
        // so, ans is string ke andar hum kuch bhi addkar sakte hai like int float
        // anything so humne ek empty string ke andar stringbuilder kpo add kar
        //diya aur yeh possible  hai 
        if(str.equals(str1)){
            System.out.println("Palindrome");
        }else{
            System.out.println("Not Palindrome");
        }
    }
}
