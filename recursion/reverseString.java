import java.util.Scanner;

public class reverseString {
    static String reversewithoutindex(String s){
        if(s.length()==0){
            return "";
        }
        String smallans=reversewithoutindex(s.substring(1));
        return smallans+s.charAt(0);

    }
    static String reverse(String s,int index){
        if(index==s.length()){
            return " ";
        }
        String smallans=reverse(s, index+1);
        return smallans+s.charAt(index); 

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.nextLine();
        System.out.println(reverse(s, 0));
        System.out.println(reversewithoutindex(s));
    }
    
}
