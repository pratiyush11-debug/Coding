// for integer find the integer is palindrome or not
public class palindrome2 {
    static boolean isPalindrome(int arr[],int left,int right){
        if(left>=right){
            return true;//base case

        }
        // if(arr[left]!=arr[right]){
        //     return false;                //first format
        // }
        // return isPalindrome(arr, left+1, right-1);
        return arr[left]==arr[right] && isPalindrome(arr, left+1, right-1);//second format


    
    }
    public static void main(String[] args) {
        int arr[]={2,2,3,2,2};
        System.out.println(isPalindrome(arr, 0, arr.length-1));


        
    }
    
}
