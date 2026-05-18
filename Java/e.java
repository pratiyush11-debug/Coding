
//print num from 1 to 50 except multiples of 3
public class e{
    public static void main(String[] args) {
        for(int num=1;num<=50;num++){
            if(num%3==0){
                continue;
            }
            System.out.println(num);
        }
    }
}