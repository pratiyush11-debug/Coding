import java.util.Scanner;
   public class bbb{
    static int[] rotate(int arr[],int k){
        int n=arr.length;
        k=k%n;
        int j=0;
        int ans[]=new int[n];
        for(int i=n-k;i<n;i++ ){
            ans[j]=arr[i];
            j++;
        }
        for(int i=0;i<n-k;i++){
            ans[j++]=arr[i];
        }
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int arr[]={1,2,3,4,5};
        int n=sc.nextInt();
        int k=sc.nextInt();
        int ans[]=rotate(arr,k);
        for(int i=0;i<n;i++){
            System.out.print(ans[i] + " ");
        }
    }
   }
