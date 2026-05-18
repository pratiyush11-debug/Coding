// given a string, find all its subsequences...
public class printsubsequence {
    static void subsequences(String s,String currans){
        //base case
        if(s.length()==0){
            System.out.println(currans);//terminate loop
            return;
        }

        //recursion 
        char curr=s.charAt(0);
        String remString=s.substring(1);
        subsequences(remString, currans + curr );// current char add hoga
        subsequences(remString, currans);//current char add nhi hoga

    }
public static void main(String[] args) {
    subsequences("abc", " ");// 2 to the power 3 =8 (subsequences)
    
}
    
}
