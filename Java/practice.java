
public class practice {
    static int [] prefixsum(int arr[]){
        int n=arr.length;
        int pref[]=new int[n];
        pref[0]=arr[0];
        for(int i=1;i<n;i++){
            pref[i]=pref[i-1]+arr[i];
        }return pref;
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4};
        int pref[]=prefixsum(arr
        );
        for(int i=0;i<arr.length;i++
        ){
            System.out.print(pref[i] + " ");
        }
    }
}
 

        
        // int n=129087689;
        // int count=0;
        // while(n>0){
        //     n=n/10;
        //     count++;
        // }
        // System.out.println(count);
        // int n=1234;
        // int sum=0;
        // while(n>0){
        //     sum=sum+n%10;
        //     n=n/10;

        // }
        // System.out.println(sum);
        // Scanner sc = new Scanner(System.in);
        // int n=sc.nextInt();
        // int ans=0;
        // for(int i=1;i<=n;i++){
        //     if(i%2==0){
        //         ans=ans-i;
        //     }
        //     else{
        //         ans=ans+i;
        //     }
        // }
        // System.out.println(ans);
        // int n=sc.nextInt();
        // int fact=1;
        // for(int i=1;i<=n;i++){
        //     fact=fact*i;
        // }
        // System.out.println(fact);
        // int week=sc.nextInt();
        // switch(week){
        //     case 1: 
        //     System.out.println("mon");
        //     break;
        //     case 2:
        //         System.out.println("tues");break;
        //     case 3:
        //         System.out.println("wed");break;
        //     default:
        //         System.out.println("error");        
        // }
        // System.out.println(week);
    //     int arr[]={1,2,2,33,4,5,6,7,8};
    //     int x=2;
    //     int cnt=0;
    //     for(int i=0;i<arr.length;i++){
    //         if(arr[i]==x){
    //             cnt++;
    //         }
    //     }
      
    //    System.out.println(cnt);
    // int arr[]={1,2,3,4,5,5,5,6};
    // int x=5;
    // int lastindex=-1;
    // for(int i=0;i<arr.length;i++){
    //     if(arr[i]==x){
    //         lastindex=i;

    //     }
    // }
    // System.out.println(lastindex);
//     int arr[]={1,1,2,2,3,4,4};
//     int n= arr.length;
//     int ans=0;
//     for(int i=0;i<n;i++){
//         for(int j=i+1;j<n;j++){
//             if(arr[i]==arr[j]){
//                 arr[i]=-1;
//                 arr[j]=-1;
//             }
//         }}
// for(int i=0;i<n;i++){
//             if(arr[i]>-1){
//                 System.out.println(arr[i]);
//             }
//         }
//     }



      
//     }

    
    

