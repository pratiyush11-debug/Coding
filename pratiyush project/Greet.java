import java.util.Scanner;
public class Greet {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter your name:");
        String name=sc.next();
        String ename=mygreet(name);
        System.out.println(ename);
}
static String mygreet(String name){
    String message= "hello"+ name;
    return message;
}
    
}
