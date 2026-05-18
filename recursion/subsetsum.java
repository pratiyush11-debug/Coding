//subsetsum find karna h array ka use karke
public class subsetsum {
    static void subsetsum(int arr[],int index,int subsetsum){
        if(index>=arr.length){
            System.out.println(subsetsum);
            
            return;
        }
        subsetsum(arr,index+1,subsetsum +arr[index]);//include the first value
        subsetsum(arr,index+1,subsetsum);}//excluded the first value
    public static void main(String[] args) {
        int arr[]={2,4,5};
        subsetsum(arr, 0, 0);
    }
    
}
