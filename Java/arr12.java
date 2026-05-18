//  sort an array having only 0s and 1s..
import java.util.Scanner;
public class arr12 {
    static void sortarr(int arr[]){
        int n=arr.length;
        int count=0;
        for(int i=0;i<n;i++){
            if(arr[i]==0){
                count++;

            }
        }
        System.out.println(count);
        
        for(int i=0;i<n;i++){
            if(i<count){
                arr[i]=0;

            }else{
                arr[i]=1;
            }

        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("input array: ");
        int arr[]=new int[4];
        int n=arr.length;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        sortarr(arr);
        System.out.println("the sorted array is: ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
        }
    }
    
}
