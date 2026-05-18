// their is target x which we have to find if the x is present in the arr then print the index of the array
//where the element is present and if the element is not present the print -1 as an output.
import java.util.Scanner;
public class searcharr {
    public static void main(String[] args) {
        int [] arr= {1,3,5,8};
        Scanner sc = new Scanner(System.in);
        int x= sc.nextInt();
        int ans=-1;//we are initializing as -1 beacuse we  if x not found so the ans will be -1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==x){
                ans=i;
            }
           
            
            
        } System.out.println("the ans is:" + ans);
             
    }
    
}
