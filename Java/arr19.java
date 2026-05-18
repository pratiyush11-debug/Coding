// printing the 2d array sum.
import java.util.Scanner;

public class arr19 {
    

    static int[][] sumofarray(int arr1[][],int r1,int c1,int arr2[][],int r2,int c2){
        if(r1!=r2 || c1!=c2){
            System.out.println("wrong input!!!!");
            
        }
        int sum[][]=new int [r1][c1];
        for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++){
                sum[i][j]=arr1[i][j]+arr2[i][j];
            }
        }return sum;
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
       
        int r1=sc.nextInt();
        int c1=sc.nextInt();
        System.out.println( "the dimension of matrix is "+ r1*c1);
         int arr1[][]=new int[r1][c1];
         System.out.println("eneter the arr1 elements: ");
          for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++){
                arr1[i][j]=sc.nextInt();
            }
          }
          System.out.println("eneter the arr2 elements: ");
           int arr2[][]=new int[r1][c1];
           for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++){
                arr2[i][j]=sc.nextInt();
            }
          }
        int ans[][]=sumofarray(arr1, r1, c1, arr2, r1, c1);
        System.out.println("the sum of both array is :  ");
        for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++){
                System.out.print(ans[i][j] + " ");
            }
            System.out.println();
          }
          
    }
    
}
