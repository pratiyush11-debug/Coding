import java.util.Scanner;

public class array {
    static void printarr(int arr[],int index){
        if(index==arr.length){
            return;
        }
       // printarr(arr, index+1);
        System.out.println(arr[index]);
        printarr(arr, index+1);
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[]=new int[5];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        
        printarr(arr, 0);
    }
    
}
