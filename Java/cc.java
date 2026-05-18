
import java.util.*;
 class calculator { 
    int a;
    int b;
    calculator(int x,int y){
        int a=x;
        int b=y;
        System.out.println("constructor calling");

    }
    int add(int a,int b){
         return a+b;
        
    }
    int sub(int a,int b){
        
        return a-b;
    }
 }
   
public class cc{
    public static void main(String[] args) {
        calculator calc=new calculator(5,7);
        Scanner sc = new Scanner(System.in);
        
    
        int a;
        int b;
        
        System.out.println(calc.sub(5,6));
         System.out.println(calc.add());


        

    
}
}
