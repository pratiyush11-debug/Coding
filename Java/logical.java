import java.util.Scanner;

public class logical {public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
    int num=sc.nextInt();
    if(num %2==0 && num%3==0){
        System.out.println("ans is: " + num);
    }
    else{System.out.println("error");}

}
    
}
