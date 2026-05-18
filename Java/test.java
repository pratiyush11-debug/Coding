import java.util.Scanner;
public class test{
    static int[] rotation(int arr[],int k){
        int n=arr.length;
        k=k%n;
        int ans[] = new int [n];
        int j=0;
        for(int i=n-k;i<n;i++){
            ans[j++]=arr[i];

        }
        for(int i=0;i<n-k;i++){
            ans[j++]=arr[i];
        }
        return ans;}
        static void swap(int arr[],int i,int j ){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;

        }
        static void reverse(int arr[]){
            int i=0;
            int n=arr.length;
            int j=n-1;
            while(i<j){
                swap(arr, i, j);
                i++;j--;
            }
        }
        static int[]  rotationn(int arr[],int k){
            int n=arr.length;
            k=k%n;//for reducing the time complexity
            int j=0;
            int ans[]=new int [n];
            for(int i=n-k;i<n;i++){
                ans[j++]=arr[i];

            }
            for(int i=0;i<n-k;i++){
                ans[j++]=arr[i];
            }
            return ans;

        }
        static int [] transformedarray(int nums[]){
            int n=nums.length;
            int result[]=new int[n];
            for(int i=0;i<n;i++){
                int curr=i;
                
                if(nums[i]>0){
                    for(int step=0;step<nums[i];step++){

                    
                    curr++;//right direction
                    


                    if(curr==n){
                        curr=0;
                    }}
                    result[i]=nums[curr];
                }

                else if(nums[i]<0){
                    for(int step=0;step<Math.abs(nums[i]);step++){

                    
                    curr--;

                    if(curr==-1){
                        curr=n-1;
                    }


                }
                 result[i]=nums[curr];
            }
            else{
                 result[i]=nums[i];

            }
        }return result;

        }

        



    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int nums[]={3,-2,1,1};
        int n=nums.length;
        int result[]=transformedarray(nums);
        for(int i=0;i<n;i++){
            System.out.print(result[i]+ " ");
        }

        // int arr[]={1,2,3,4,5};
        // int k=3;
        // int ans[]=rotationn(arr, k);
        // for(int i=0;i<arr.length;i++){
        //     System.out.print(ans[i]+" ");

        // }
        // reverse(arr);
        // for(int i=0;i<arr.length;i++){
        //     System.out.print(arr[i]+ " ");
        // }

        
        
        // int arr[]=new int[5];
        // System.out.println("give input for no of rotation: ");
        // int k=sc.nextInt();
        // int n=arr.length;
        // System.out.println("take input of array: ");
        // for(int i=0;i<n;i++){
        //     arr[i]=sc.nextInt();
        // }
        
        // int ans[]=rotation(arr, k);
        // for(int i=0;i<n;i++){
        //     System.out.print(ans[i] + " ");
    

       
        
      
        
    }
}
