public class FindLength_3 {
    public static void  length(Node head){
        int count =0;
        while(head!=null){
            count++;
            head=head.next;
           // count++;
            //System.out.println(count);
        }
        System.out.println("the length of the list is: "+count);

    }
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }
    }
    public static void main(String[] args) {
        Node a= new Node(2);
        Node b=new Node (3);
        Node c= new Node (4);
        a.next=b;
        b.next=c;
        length(a);

        
    }
    
}
