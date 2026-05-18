 import java.util.Scanner;
 public class arr7 {
    public static void main(String[] args) {
        int count =0;
        int arr[] = {4,2,3,5,1,6};
        int n= arr.length;
        Scanner sc= new Scanner(System.in);
        int target=7;
        for(int i=0;i<n;i++){
            
            for(int j=i+1;j<n;j++){
                
                if(arr[i] + arr[j] ==target){
                    count++;
                }
            }
        }
        
        System.out.println(count);
        
    }
}
