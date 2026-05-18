// a function calling itself with different parameters and a base case to terminatethe loop.
//in recursion we solve a big problem by solving smaller sub problems.
public class naturalno {
    static void printincreasing(int n){
        if(n==1){
            System.out.println(1);
            return;
        }
        //print(n-1);
        //System.out.println(n);
        printincreasing(n-1);
        System.out.println(n);

    }
    static void printdecreaing(int n){
        if(n==1){
            System.out.println(1);
            return;
        }
        System.out.println(n);
        printdecreaing(n-1);
    }
    public static void main(String[] args) {
        int n=4;
        System.out.println("the increasing natural no is: ");
        printincreasing(n);
        System.out.println("the decreasing natural no is: ");
        printdecreaing(n);
       
        
    }

}
    

