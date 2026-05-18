// sarei subsequence nikalna hai aur arrayList mai return karna hai iss question mai
import java.util.ArrayList;
public class subsequence {
    static ArrayList<String> ssq(String s){
        ArrayList<String> ans= new ArrayList<>();
        //base case
        if(s.length()==0){
            ans.add(" ");
            return ans;
        }

        // recursion
        // ArrayList<String> ans= new ArrayList<>();
        char curr=s.charAt(0);


        ArrayList<String> smallans=ssq(s.substring(1));
        //selfwork
        for(String ss: smallans){
            ans.add(ss);
            ans.add(curr +ss);
        }
        return ans;


    }
    public static void main(String[] args) {
        ArrayList<String> ans= ssq("abc");
        for(String ss:ans){
        System.out.println(ss);
        
    }
}
}
