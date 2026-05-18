//frequecy array 
import java.util.Scanner;
public class frequencyaarray {
    static int[] frequency(int arr[]){
        int []freq=new int[100005];//creating frequecy array.
        for(int i=0;i<arr.length;i++){
            freq[arr[i]]=freq[arr[i]]+1;//need practice of this question imp and common
        }
        return freq;

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
                int arr[]={1,2,45,65,87,23};
        int freq[]=frequency(arr);
        int q=sc.nextInt();//giving input of ki kitna query check karna hai
        while(q>0){
            int x=sc.nextInt();//yeh x input se hum konsa konsa query check karna hai woh input le rhe hai  
            if(freq[x]>0){//agar frequecy arrsay mai hai toh print karega yes warna no...
                System.out.println("yes");
            }else{
                System.out.println("no");
            }
            q--;// agar q-- nhi lenge toh phir hum kitna bhi input element leke check kar sakte hai ki 
        }//array mai woh w=element hai ki nhi hai frequency elemenr infinite loop mai chala jayega..
    }
    
}
