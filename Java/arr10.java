// find the max element in array
public class arr10 {
    public static void main(String[] args) {
        int max=Integer.MIN_VALUE;
        int arr[]={1,2,3,3,8,4,7,5,6};
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max= arr[i];
            
            }
        }
        System.out.println("  the max value is: " +max);
        
        for(int i=0;i<arr.length;i++){
            if(arr[i]==max){
                arr[i]=Integer.MIN_VALUE;
            }
            
        }
        for(int i=0;i<arr.length;i++){
            // System.out.println("the array after changing the max value to int.minvalue is: "+ arr[i] + " ");
        
        System.out.println("the array after changing the max value to int.minvalue is: "+ arr[i] + " ");
        }
        int secmax=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>secmax){
                secmax= arr[i];
            }
        }
        System.out.println("the sec max value is : " +secmax);
        
        // int secmax=0;
        // for(int i=0;i<arr.length;i++){
        //     if(arr[i]>secmax){
        //         secmax=arr[i];
        //     }
        // }
        // System.out.println(secmax);
        
          
    }
    
}
