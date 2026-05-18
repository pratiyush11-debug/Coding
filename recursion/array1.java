// given an array arr of size n and an integer x. the task is to find all the indices of the integer x in the array
public class array1 {
    static void findAllindices(int arr[],int index,int target){
        if(index==arr.length){
            return;
        }
        if(arr[index]==target){
            System.out.println("the indices are: "+index);
        }
         findAllindices(arr, index+1, target);
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,2,5,5};
        int target=5;
        findAllindices(arr, 0, target); 

    }
}
