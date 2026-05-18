
public class frogjump {
    static int bestmethod(int h[],int n,int index){
        if(index==n-1){//first base case
            return 0;
        }
        int opt1=bestmethod(h, n, index+1)+ Math.abs(h[index]-h[index+1]);//HARD QUESTION
        if(index==n-2){//second base case
            return opt1;
        }
        int opt2=bestmethod(h, n, index+2) + Math.abs(h[index]-h[index+2]);
        return Math.min(opt1,opt2);

    }
    public static void main(String[] args) {
        int h[]={10,30,40,20};
        System.out.println(bestmethod(h, h.length, 0));
    }
    
}
