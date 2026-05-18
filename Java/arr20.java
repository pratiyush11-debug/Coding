import java.util.Scanner;

public class arr20 {
    static void printmatrix(int [][] matrix){
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[i].length;j++){
                System.out.print(matrix[i][j] + " ");
            }System.out.println();
        }
    }
    static void  multiplicationofarray(int a[][],int r1,int c1,int b[][],int r2,int c2){
        if(c1 !=r2){
            System.out.println("wrong input: multiplication not possible");
            return ;
        }
        int[][] mul=new int[r1][c2];
        for(int i=0;i<r1;i++){//row
            for(int j=0;j<c2;j++){//column
                for(int k=0;k<c1;k++){//number of elements

                
                mul[i][j] += (a[i][k]*b[k][j]);
            }
        }
    }
    System.out.println("the multiplication of 2 matrix is : ");
    printmatrix(mul);

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r1=sc.nextInt();
        int c1=sc.nextInt();
        int a[][]=new int[r1][c1];
        System.out.println("input of a: ");
        for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++){
                a[i][j]=sc.nextInt();
            }
        }
        int r2=sc.nextInt();
        int c2=sc.nextInt();
        System.out.println("input of b: ");
        int b[][]=new int [r2][c2];
        for(int i=0;i<r2;i++){
            for(int j=0;j<c2;j++){
                b[i][j]=sc.nextInt();
            }
        }
        System.out.println("matrix 1: ");
        printmatrix(a);
        System.out.println("matrix 2: ");
        printmatrix(b);
        multiplicationofarray(a, r1, c1, b, r2, c2);
    
        
        
    

    }
    
}
