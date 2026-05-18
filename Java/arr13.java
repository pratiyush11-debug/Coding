//two pointers approach (very imp)
import java.util.Scanner;
public class arr13 {
    static void swap(int arr[],int i,int j){
      int temp=arr[i];
      arr[i]=arr[j];
      arr[j]=temp;
    }
    static void sortarr(int arr[]){
        int n=arr.length;
        int left=0;
        int right=n-1;
        while(left<right){
        if(arr[left]==1 && arr[right]==0){//time complexity  has been reduced in two pointer.
            swap(arr, left, right);
            left++;
            right--;
        }
        if(arr[left]==0){
            left++;
        }
        if(arr[right]==1){
            right--;
        }
    }}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[]=new int[8];
        int n=arr.length;
        System.out.println("the array is: ");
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
