import java.util.Scanner;

public class arr18 {
    static int[] prefixsum(int arr[]){
        Scanner sc = new Scanner(System.in);
        int n=arr.length;
        for(int i=1;i<n;i++){
            arr[i]=arr[i]+arr[i-1];
        }return arr;

        
      
            
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         int n=sc.nextInt();
        int[] arr=new int[n+1];
        System.out.println(n);
       
        
        for(int i=1;i<=n;i++){
            arr[i]=sc.nextInt();

        }
        int prefsum[]=prefixsum(arr);
      for(int i=1;i<=n;i++){
        System.out.print(arr[i] + " ");
      }
        System.out.println("enter queries: ");
        int q=sc.nextInt();
        while(q-->0){
            int l=sc.nextInt();
            int r=sc.nextInt();
            int ans=prefsum[r]-prefsum[l-1];
            System.out.println("sum: " + ans );

        }

    }
    
}
