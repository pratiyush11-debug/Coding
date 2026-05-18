import java.util.Scanner;
public class palindrome {
    static String reverse(String s,int index){
        if (index==s.length()){
            return " ";
        }
        String smallans=reverse(s, index+1);
        return smallans+s.charAt(index);

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s= sc.nextLine();
        System.out.println(reverse(s, 0));
        String rev=reverse(s, 0);
        if(rev.equals(s)){
            System.out.printf("%s is Palindrome",s);
        }else{
            System.out.printf("%s is not Palindrome" ,s);
        }
       
        
    }
    
}
