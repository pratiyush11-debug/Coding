public class power {
    static int pow(int p,int q){
        if(q==0){
            return 1;//base case

        }
        return pow(p,q-1)*p;// let recursion do thier work!! faith...
    }
    public static void main(String[] args) {
        System.out.println(pow(5, 4));
        
    }
    
}
