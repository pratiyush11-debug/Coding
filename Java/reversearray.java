//travering array from right side 
public class reversearray {
//     static int[] reverse(int arr[]){
//         int n=arr.length;
//         int ans[]=new int[5];
//         int j=0;//for storing value in ans 
//         for (int i=n-1;i>=0;i--){
//             ans[j]=arr[i];
//             j++;

//         }
//         return ans;
//     }
//     public static void main(String[] args) {
//         int[] arr={1,2,3,4,5};
//         int []ans =reverse(arr);
//         for(int i=0;i<ans.length;i++){
//         System.out.println(ans[i] + " ");
//         }
//     }
    
// }
static int[] reverse(int arr[]){
    int n=arr.length;
    int [] ans=new int[5];
    int j=0;
    for(int i=n-1;i>=0;i--){
        ans[j++]=arr[i];
    }

    return ans;
}
public static void main(String[] args) {
    int arr[]={1,2,3,4,5};
    int ans[]=reverse(arr);
    for(int i=0;i<ans.length;i++){
        System.out.println(ans[i] + " ");
    }
}

}
