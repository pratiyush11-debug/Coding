public class doublyLinkedList_6 {
    public static class Node{
        int val;
        Node next;
        Node prev;
        Node(int val){
            this.val=val;
        }
    }
    public static void display(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.val+" ");
            temp=temp.next;
        }System.out.println();
    }
    public static void display2(Node tail){
        Node temp=tail;
        while(temp!=null){
            System.out.println(temp.val+" ");
            temp=temp.prev;
        }System.out.println();
    }
   public static void display3(Node random){
    Node temp=random;
    while(temp.prev!=null){
        temp=temp.prev;

    }
    //printing the list
    while(temp!=null){
        System.out.println(temp.val+" ");
        temp=temp.next;
    }
    System.out.println();
   }
   public static Node insertionAtHead(Node head,int x){
    Node t= new Node(30);
    t.next=head;
    head.prev=t;
    head=t;
    return head;
   }
   public static void insertAtidx(Node head,int idx,int x){
    Node s= head;
    for(int i=1;i<idx-1;i++){
        s=s.next;
    }
    Node r=s.next;//index
    Node t= new Node(x);
    s.next=t;
    t.prev=s;
    t.next=r;    
    r.prev=t;

   }
    public static void main(String[] args) {
        Node a= new Node(10);
        Node b=new Node(12);
        Node c= new Node(13);
        Node d= new Node(15);
        a.prev=null;
        a.next=b;
        b.prev=a;
        b.next=c;
        c.prev=b;
        c.next=d;
        d.prev=c;
        d.next=null;
        display(a);
        display2(d);
        display3(b);
        Node newHead= insertionAtHead(a, 35);
        display(newHead);
        insertAtidx(a, 3, 56);
        display(a);


        
    }
    
}
