// print the largest and smallest element of the array 

import java.util.Arrays;

public class arr6 {
    public static void main(String[] args) {
        
        int arr[]=
        {1,4,5,3,2,6,7,6};
        Arrays.sort(arr);
        System.out.println(" the sorted array is: " +Arrays.toString(arr));// if we are using arrays.sort method so we need ans we have write array .tostring() tehn only it will the correct output!!
       
        int ans[]={arr[0],arr[arr.length-1]};
        
        System.out.println(Arrays.toString(ans));
        System.out.println("the largest is : " + arr[arr.length-1]);
        System.out.println("teh smallst is: " + arr[0]);

        
    }
    
}
