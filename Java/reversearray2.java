 //revrseing array by swapping
 public class reversearray2 {
    static void  swapping(int arr[],int i,int j){
    arr[i]=arr[i]+arr[j];
    arr[j]=arr[i]-arr[j];
    arr[i]=arr[i]-arr[j];

    }
    static void reverse(int arr[]){
        int i=0;
        int n=arr.length;
        int j=n-1;
        while(i<j){
        swapping(arr,i,j);
        i++;
        j--;
        
    }
}
public static void main(String[] args) {
    int arr[]={1,2,3,4,5,6};
    reverse(arr);
    for(int i=0;i<arr.length;i++){
        System.out.println(arr[i] + " ");
    }
}

}
