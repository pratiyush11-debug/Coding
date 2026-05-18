//given an integer array arr ,return the prefix sum or running sum in the array without using another array.

import java.util.Scanner;

public class arr17 {
    static void prefixsum(int arr[]){
        int n=arr.length;
        for(int i=1;i<n;i++){
            arr[i]=arr[i]+arr[i-1];
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        n=arr.length;
        
        
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }prefixsum(arr);
    
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
    }
    }
    
}
 