public class practicee {
    static int[] transformedarray(int nums[]){
        int n=nums.length;
        int result[]=new int[n];
        for(int i=0;i<n;i++){
            int curr=i;
            if(nums[i]>0){
                for(int step=0;step<nums[i];step++){
                    curr++;

                    if(curr==n){
                        curr=0;
                    }
                }
                result[i]=nums[curr];

            }
            else if(nums[i]<0){
                for(int step=0;step<Math.abs(nums[i]);step++){
                    curr--;
                    if(curr==-1){
                        curr=n-1;
                    }
                }
                result[i]=nums[curr];
            }
            else{
                result[i]=nums[i];
            }
        }
        return result;
    }
    public static void main(String[] args) {
        int nums[]={3,-2,1,1};
        int result[]=transformedarray(nums);
        for(int i=0;i<result.length;i++){
            System.out.print(result[i]+" ");
        }
        
    }
    
}
