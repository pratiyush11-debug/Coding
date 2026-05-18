//remove all the occurance of 'a' from the string 'akansha';

import java.util.Scanner;

public class removeA {
    static String removeA2(String s){
        if(s.length()==0)
             return " ";
            String smallans=removeA2(s.substring(1));//approach 2 
             char currchar=s.charAt(0);// direct String se kar diya recursion idex ka use nhi kiya
        if(currchar=='a'){
            return smallans;
        }else{
            return currchar+smallans;
        }

    }
    static String removea(String s,int index){
        //base case
        if(index==s.length()){
            return " ";
        }
        //recursion
        String smallans =removea(s, index+1);
        //self work
        char currchar=s.charAt(index);// approach 1
        if(currchar=='a'){// index use karke array ke jesa isko bhi traverse kiya hai
            return smallans;
        }else{
            return currchar+smallans;
        }

    } 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.nextLine();
        System.out.println(removea(s, 0));
        System.out.println(removeA2(s));
    }
    
}
