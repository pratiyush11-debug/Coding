import java.util.Scanner;
public class nestedswitch {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int emp=sc.nextInt();
        String dept=sc.next();
        switch(emp){
            case 1:
                System.out.println("ayush");
                break;
                case 2:
                System.out.println("jatin");
                break;
                case 3:
                System.out.println("emp3");
                switch(dept){
                    case "deptno":
                    System.out.println("1");
                    break;
                    case "management":
                    System.out.println("store");
                    break;
                    case "default":
                    break;
                }break;
                default:
                System.out.println("nothing");

            
        }
    }
}
