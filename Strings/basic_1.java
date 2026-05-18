public class basic_1{
    public static void main(String[] args) {
        String str="Pratiyush";
        System.out.println(str.contains("uysh"));
        String str1="abc";
         System.out.println(str1+10+20);
         // the ans is abc1020 because it goes from left to right
         String str2="abc";
         System.out.println(str2+(10+20));
         //in this case the bracket will be solved first
         // and it will print abc30
         
    }
}