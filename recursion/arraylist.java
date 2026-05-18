//same question as array1 but we are using array list

import java.util.ArrayList;

public class arraylist {
    static ArrayList<Integer> findAllIndices(int arr[],int index,int target){
        if(index==arr.length){                        //ArrayList<Integer> ans = new ArrayList<>();
                   return new ArrayList<>();//empty arraylist// return ans;
        }
        ArrayList<Integer> ans=new ArrayList<>();
        if(arr[index]==target){
            ans.add(index);//ans:{3}
        }
        ArrayList<Integer> smallans=findAllIndices(arr, index+1, target);
        ans.addAll(smallans);//ans:{3,5,6}
        return ans;

    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,4,4};
        int target=4;
        System.out.println("the index at which target is present is: "+findAllIndices(arr, 0, target));

        
    }
    
}
