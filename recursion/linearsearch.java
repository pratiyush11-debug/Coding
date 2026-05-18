import javax.sound.sampled.SourceDataLine;

public class linearsearch {
    static boolean search(int arr[],int index,int target){
        
        if(index==arr.length){
            return false;
        }
        if(arr[index]==target){
           return true;
        }
     
    //    if(search(arr, index+1, target)==true){
    //     return true ;                          approach 1
        
    //    }else{
    //     return false;
    //    }
        
        return search(arr, index+1,target);// approach 2
       
 
        }

    
    public static void main(String[] args) {
        int[] arr={1,2,3,9,5,6};
        int target=6;
        System.out.println(search(arr, 0, target));
        if(search(arr, 0, target)){
            System.out.println("yes");
        }else{
            System.out.println("no");
        }
    }
    
}
