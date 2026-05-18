public class StringCompression_8 {
    public static void main(String[] args) {
        String str="aaabbcccdd";
        int count=1;
        String ans=""+str.charAt(0);
        for(int i=1;i<str.length();i++){
            char curr=str.charAt(i);
            char prev=str.charAt(i-1);
            if(curr==prev){
                count++;

            }else{
               if(count>1) ans=ans+count;
                count=1;
                ans=ans+str.charAt(i);
            }}
            if(count>1) ans=ans+count;
        
        System.out.println(ans);
    }
    
}
