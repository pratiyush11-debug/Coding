
import java.util.*;
public class toggle_3 {
    public static void main(String[] args) {
        // with String builder
        Scanner sc= new Scanner (System.in);
        StringBuilder str=new StringBuilder(sc.nextLine());
        for(int i=0;i<str.length();i++){
            boolean flag=true;//capital A-65
            char ch=str.charAt(i);
            if(ch==' ') continue;
            // if(ch>=65&& ch<=91 || ch>=97 && ch<=212) {
            //     System.out.println(str);
            // }
            int ascii=(int)ch;
            if(ascii>=97){ 
                flag=false;// small
            }
            if(flag==true){
                ascii +=32;
                char dh=(char)ascii;
                str.setCharAt(i, dh);
            }else{
                ascii -= 32;
                char dh=(char)ascii;
                str.setCharAt(i, dh);
            }
        }
        System.out.println(str);
    }
    
}
