public class fractionclass_11 {
    public static Fraction add(Fraction f1,Fraction f2 ){
        int num=(f1.numerator*f2.denomenator)+(f2.numerator*f1.denomenator);
        int deno=f1.denomenator*f2.denomenator;
        Fraction f3= new Fraction(num, deno);
        return f3;

    }
    public static class Fraction{
        int numerator;
        int denomenator;
        public Fraction(int numerator,int denomenator){
            this.numerator=numerator;
            this.denomenator= denomenator;
            simplify();

        }
        public int gcd(int a,int b){
            if(b==0) return a;
            return gcd(b,a%b);

        }
        public void simplify(){
            int hcf=gcd(numerator,denomenator);
            numerator=numerator/hcf;
            denomenator=denomenator/hcf;
            
        }

    }
    public static void main(String[] args) {
        Fraction f1= new Fraction(14,21);
        Fraction f2= new Fraction(35, 14);
        Fraction f3= add(f1, f2);
        System.out.println(f3.numerator+"/"+f3.denomenator);
        //f1.simplify();
        // System.out.println();
        // System.out.println(f1.numerator+"/"+f1.denomenator);
       
        // System.out.println(f1.numerator+"/"+f1.denomenator);
        
    }
    
}
