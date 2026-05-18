import java.util.Arrays;
import java.util.Scanner;
public class array {
    public static void main(String[] args) {
        int[] arr= new int[4];
        Scanner sc =new Scanner(System.in);
        arr[0]=1;

        System.out.println(arr[0]);
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));

    }
}
