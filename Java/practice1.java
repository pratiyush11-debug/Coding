 import java.util.Scanner;
 public class practice1{
    static void swap(int arr[],int i,int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
    static void sortarr(int arr[],int i,int j){
        int n=arr.length;
        int left=0;
        int right=n-1;
        while(left<right){
            if(arr[left]==1 && arr[right]==0){
                swap(arr, left, right);
                left++;right--;
            }
            if(arr[left]==0){
                left++;
            }
            if(arr[right]==1){
                right--;
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[]=new int[6];
        int left=0;int right=arr.length-1;
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        sortarr(arr, left, right);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
    }
//     static void swap(int arr[],int i,int j){
//         int temp=arr[i];
//         arr[i]=arr[j];
//         arr[j]=temp;

//     }
//     static void reverse(int arr[],int i,int j){
//         while(i<j){
//             swap(arr, i, j);
//             i++;j--;
//         }
//     }
//     static void rotation (int arr[],int k){
//         int n=arr.length;k=k%n;
//         reverse(arr, 0, n-k-1);
//         reverse(arr, n-k, n-1);
//         reverse(arr, 0, n-1);
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n=sc.nextInt();
//         int arr[]=new int [n];
//          n=arr.length;
//          for(int i=0;i<n;i++){
//             arr[i]=sc.nextInt();
//          }
//          int k=sc.nextInt();
//          rotation(arr, k);
//          for(int i=0;i<n;i++){
//             System.out.print(arr[i] + " ");
//          }
//     }
}
