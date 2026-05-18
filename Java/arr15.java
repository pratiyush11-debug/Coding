import java.util.Scanner;

public class arr15 {
    static int[] sortsquare(int arr[]){
        int n=arr.length;
        int left=0;
        int right=n-1;
        int j=0;
        int ans[]=new int [n];
        while(left<= right){
            if(Math.abs(arr[left]) >Math.abs(arr[right])){
                ans[j]=arr[left]*arr[left];
                left++;
                j++;


            }else{
                ans[j++]=arr[right]*arr[right];
                right--;
            }}
        
        return ans;
        

        }



    
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
   
        
         int arr[]={-10,-5,5,2,6,5};
         int n=arr.length;
       
        
         
         int ans[]=sortsquare(arr);
         for(int i=0;i<n;i++){
            System.out.print(ans[i] + " ");
         }
         System.out.println();
         for(int i=n-1;i>=0;i--){
            System.out.print(ans[i] + " ");
         }
        



    }
}

