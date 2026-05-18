//time complexity in best case  is big of n after optimization
public class bestcasebuublesort_2 {
    static void bestcase(int arr[]){
        int n=arr.length;
        for(int i=0;i<n-1;i++){
            boolean flag=false;// swapping ho rhi hai h yaanhi
            for(int j=0;j<n-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    flag=true;
                }

            }
            if(flag==false){
                return;
            }
        }
        
    }
    public static void main(String[] args) {
        int arr[]={5,4,2,3,1};
        bestcase(arr);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+ " ");
        }
    }
    
}
