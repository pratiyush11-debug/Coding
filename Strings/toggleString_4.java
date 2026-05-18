import java.util.*;
public class toggleString_4 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String str="Pratiyush";
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch==' ') continue;
            int ascii=(int)ch;//time complexity is too much 
            //as it is creating always substring 
            boolean flag=true;//capital
            if(ascii>=97) flag=false;//smalll
            if(flag==true){
                ascii +=32;
                char dh=(char)ascii;
                str=str.substring(0, i)+dh+str.substring(i+1);
            }else{
                ascii -= 32;
                char dh=(char)ascii;
               str= str.substring(0, i)+dh+str.substring(i+1);
            }}
        System.out.println(str);
    }
}
