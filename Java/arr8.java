// find the number of triplet whose sum is equal to x or target

public class arr8 {
    public static void main(String[] args) {
       
        int count=0;
        
        int x=12; 
        int arr[] ={4,3,5,6,2,1};
        int n=arr.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                for(int k=i+2;k<n;k++){
                    if(arr[i]+arr[j]+arr[k]==x){
                        count++;

                    }
                }
            }

        }
        System.out.println(count);
    }
    
}
