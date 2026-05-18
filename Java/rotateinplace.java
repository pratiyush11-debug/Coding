import java.util.Arrays;
import java.util.Scanner;
public class rotateinplace {
    static void swap(int arr[],int i,int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
    static  void reverse(int arr[],int i,int j){
        while(i<j){
            swap(arr,i,j);
            i++;j--;
        }
    }
    static void rotate(int arr[],int k){
        int n=arr.length;
        k=k%n;
    
        reverse(arr,0,n-k-1);
        reverse(arr, n-k, n-1);
        reverse(arr,0,n-1);

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[]={1,2,3,4,5,6,7};
        System.out.println("no of element in array: ");
        int n=sc.nextInt();
        System.out.println("number of rotation is: ");
        int k=sc.nextInt();
        System.out.println("the original array is: " + Arrays.toString(arr));
        rotate(arr,k);
        System.out.println("after rotation the array is: ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
        }
    }
    
}
