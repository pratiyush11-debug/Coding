import java.util.Scanner;

public class sumarr {
    static int sum(int arr[],int index){
        if(index==arr.length-1){
            return arr[index];
        }
        int smallans=sum(arr, index+1);
        return smallans+arr[index];
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[]=new int[5];
        System.out.println("element of array is: ");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();

        }
        System.out.println("the sumof  the array is: " + sum(arr, 0));
    }
    
}

