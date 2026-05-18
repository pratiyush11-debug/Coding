// count the no of element which is strictly greater than x
public class arr4 {
    public static void main(String[] args) {
       int x=8;
       int arr[] = {1,2,3,5,6,7,8,9};
       int count=0;
       for(int i=0;i<arr.length;i++){
        if(arr[i]>x){
            count++;
        }
       }
       System.out.println("the count is: " + count);

    }
    
}
