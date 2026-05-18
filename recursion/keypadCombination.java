// given a string containg digit from 2-9 inclusive, return all letter combination that the number could represent. return the naswer in any order
public class keypadCombination {
    static void combination(String dig,String[] kp,String result){
        if(dig.length()==0){
            System.out.print(result + " ");
            return ;
        }
        int currNum=dig.charAt(0)-'0';
        String currChoice=kp[currNum];
        for(int i=0;i<currChoice.length();i++){
            combination(dig.substring(1), kp, result + currChoice.charAt(i));

        }

    }
  public static void main(String[] args) {
    String dig="79";
    String[] kp={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
    combination(dig, kp, "");
  }  
}
