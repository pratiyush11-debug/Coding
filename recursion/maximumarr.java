import java.util.Scanner;

public class maximumarr {
    static int max(int arr[],int index){
        if(index==arr.length-1){
            return arr[index];
        }
        int smallans=max(arr, index+1);
        return Math.max(smallans,arr[index]);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[]=new int[5];
        System.out.println("element of array is: ");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();

        }
        System.out.println("the maximum value in the array is: " + max(arr, 0));
    }
    
}
