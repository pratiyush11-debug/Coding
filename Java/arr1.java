import java.util.Scanner;

public class arr1 {
    static void printarray(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int arr[] = new int[5];
        int ans=0;
        Scanner sc = new Scanner (System.in);

        for(int i=0;i<5;i++){
            
            arr[i]=sc.nextInt();
            
        }
        printarray(arr);
        
        
    }
}
