// find if the array is sorted or not
public class arr5 {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,3,6,7};
        boolean check= true;
        for(int i=1;i<arr.length;i++){
            if(arr[i]<arr[i-1]){
                check= false;
                break;

            }
            

        }
        System.out.println(check);


    }
    
}
