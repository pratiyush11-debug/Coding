public class pracice {
    public static void bubblesortt(int arr[],int n){
        n=arr.length;
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
    }
    public static void main(String[] args) {
        int arr[]={2,3,1,4,5};
        int n=arr.length;
        bubblesortt(arr, n);
        for(int i=0;i<n;i++){

        
        System.out.println(arr[i]);
    }
    
}}
