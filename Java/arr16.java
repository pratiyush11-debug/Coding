//given an integer array arr ,return the prefix sum or running sum in the array while using another arrray.

import java.util.Scanner;

public class arr16 {
 static int[] prefixsum(int arr[]){
    int n=arr.length;
    int[] pref=new int[n];
     pref[0]=arr[0];
     for(int i=1;i<n;i++){
        pref[i]=pref[i-1]+arr[i];
     }
return pref;

 } 
 public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n=sc.nextInt();
    int arr[]=new int[n];
    n=arr.length;
 
    for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
    }
 
       int pref[]=prefixsum(arr);
    for(int i=0;i<n;i++){
        System.out.print(pref[i] + " ");
    }


    
 }   
}
