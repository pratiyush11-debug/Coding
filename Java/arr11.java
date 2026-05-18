//  / given an aaray consisting of integer, return the first value that is repeating in array and if their is ni value of repeating then print -1
 public class arr11 {
    static int array(int a[]){
        
           for(int i=0;i<a.length;i++){
           for(int j=i+1;j<a.length;j++){
                 if(a[i]==a[j]){
                   return a[i];
               }}}
               return -1;
            
        }         
           public static void main(String[] args){
            int a[]={1,2,3,4,2,3,5,6};
            System.out.println(array(a));
            // System.out.println();
            
            // for(int i=0;i<a.length;i++){
            //     System.out.print(a[i] + " ");
            // }

           }}
                  
    
      
    
    

