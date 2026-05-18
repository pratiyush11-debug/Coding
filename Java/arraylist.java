//we have a collections pacage in which their is reverse method so we can do it 
// by import java.util.Collections then Collection.reverse(list); then it will get reverse
import java.nio.channels.Pipe.SourceChannel;
import java.util.ArrayList;
import java.util.Collections; 
public class arraylist {
    static void reverse(ArrayList<Integer> list){
        int i=0;
        int j=list.size()-1;
        while(i<j){
            //swapping in array list...
            Integer temp=Integer.valueOf(list.get(i));
            list.set(i,list.get(j));
            list.set(j,temp);
            i++;
            j--;
        }

    }
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        list.add(1);
        list.add(895);
        list.add(3);
        System.out.println(list);
        reverse(list);
        System.out.println(list);
        Collections.sort(list);//it will sort the list
        System.out.println(list);
        Collections.sort(list,Collections.reverseOrder());//sort and print in reverse order by using it
        System.out.println(list);
        // sorting in string array list
        ArrayList<String> l1=new ArrayList<>();
        l1.add("hello");
        l1.add("taras");
        l1.add("Pratiyush");
        System.out.println(l1);
        Collections.sort(l1);
        System.out.println(l1);

    }
    
}
