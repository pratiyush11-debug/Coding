public class shadowing {
     static int x=30;
     public static void main(String[] args) {
        System.out.println(x);//30
        int x=20;
        System.out.println(x);//20
        pratiyush();
     }
    static void pratiyush(){
        int x=30;
        System.out.println(x);//30
    }
}
