import java.util.Scanner;
//time complexity= big o of(n sqaure) space complexity =big o of(  1);
// bubble sort is a statble algorithm because we dont swap equal elememts.
//inplace alogorithm:
//ese algorithm jo jisme ek hi array pai kaam ho rha hai 
//so bubble sort is a inplace alogorithm beacause we dont take another array
//we are working on the same array

public class BubbleSort_1{
    static void bubblesort(int arr[]){
        int n=arr.length;
        // n-1 ka matlab ki i=0 to i=n-2 tak jayega
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-i-1;j++){
//n-i-1 isiliye kiya kyuki bubble sort mai jo largest element hota hai
//har ek pass mai usse sort karte jatei hai isiliye usko phir se check nhi karte
                 if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                 }
            }
        }
    }
    public static void main(String[] args) {
        
        int arr[]=new int[5];
        Scanner sc = new Scanner(System.in);
       int  n=arr.length;
       System.out.println("enter the elements of array: ");
       for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
       }
       System.out.println("the elements after sorting are: ");
       bubblesort(arr);
       for(int i=0;i<n;i++){
        System.out.print(arr[i]+ " ");
       }
        
    }

}