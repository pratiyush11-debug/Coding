public class NodefromLast_5 {
    public static Node NthNode(Node head,int n){
        int size=0;
        Node temp=head;
        while(temp!=null){
            temp=temp.next;
            size++;
        }
        int m=size-n+1;
        //mth node from last
        temp=head;
        for(int i=1;i<=m-1;i++){
            temp=temp.next;
        }
        return temp;
    }
        public static Node nthNode2(Node head,int n){
           Node slow=head;
           Node fast=head;
           for(int i=1;i<=n;i++){
            fast=fast.next;

           }
           while(fast!=null){
            fast=fast.next;
            slow=slow.next;
           }    
           return slow;     
        }
    
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;

        }
    }
    public static void main(String[] args) {
          Node a= new Node(100);
          Node b= new Node(13);
          Node c=new Node(4);
          Node d= new Node(12);
          Node e= new Node(10);
          a.next=b;
          b.next=c;
          c.next=d;
          d.next=e;

          Node q= NthNode(a,3);
          Node r=nthNode2(a, 3);
          System.out.println(q.data);
          System.out.println(r.data);

        
        
    }
    
}
