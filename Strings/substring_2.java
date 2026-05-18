public class substring_2 {
    public static void main(String[] args) {
        String str="abcd";
        for(int i=0;i<=3;i++){
            for(int j=i+1;j<=4;j++){
                // we have taken 4 because substring ek kam jata hai 
                // toh 4 liye to 3 tak jayega 
                // aur 3 pai apna d string hai
                // agar j<=3 kar denge toh phir ek kam jayega to phir 2 tak jayega
                // toh phir abc hi lega d ko uda dega 

            
        
        System.out.print(str.substring(i,j) + " ");
    }
}
}
    
}
