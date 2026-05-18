import java.util.Scanner;
public class switchcase { public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    String day =sc.nextLine();
    switch(day){
        case "mon": System.out.println("mon");
        break;
        case "tues": System.out.println("tuesday");
        break;
        default: System.out.println("invalid");
    }
}
    
}
