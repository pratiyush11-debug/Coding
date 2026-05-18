public class Implementation_4 {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }
    }
    public static class linkedlist{
        Node head=null;
        Node tail=null;
        void insertAtEnd(int val){
            Node temp=new Node(val);
            if(head==null){
                head=temp;//for empty list
                tail=temp;
            }else{
            tail.next=temp;
            tail=temp;//for adding at element at last

        }
    }
    void insertAtBegin(int val){
        Node temp= new Node(val);
        if(head==null){
            
            head=temp;
            tail=temp;

        }else{
            temp.next=head;
            head= temp;
        }
    }
    void insertAt(int idx,int val){
        Node temp1=new Node(val);
        Node temp=head;
        if(idx==size()){
            insertAtEnd(val);
            return;
        }
        if(idx==0){
            insertAtBegin(val);
            return;
        }
        if(idx<0 || idx>size()){
            System.out.println("wrong index");
            return;
        }
        for(int i=1;i<=idx-1;i++){
            temp=temp.next;
            
        } 
        temp1.next=temp.next;
        temp.next=temp1;

    }
    int getAt(int idx){
        
        Node temp=head;
        if(idx<0 || idx>size()){
            System.out.println("wrong index");
            return -1;
        }
        for(int i=1;i<=idx;i++){
            temp=temp.next;
        }
        return temp.data;
    }
    void deleteAt(int idx){
        Node temp=head;
        if(idx==0){
            head=head.next;
        }
        for(int i=1;i<=idx-1;i++){
             temp=temp.next;
        }
        temp.next=temp.next.next;
        tail=temp;//because we have to set tailfater deleteiong the data other wise it will point to the deleted data only thats why we have set our tail to temp if we deleting last index
    }
    void display(){
        Node temp=head;
        while(temp!= null){
           System.out.print(temp.data +" "); 
           temp=temp.next;
        }
        System.out.println();
    }
    int size(){
        int count=0;
        Node temp=head;
        while(temp!=null){
            count++;
            temp=temp.next;
            
        }
        return count;


    }

    }
    public static void main(String[] args) {
        linkedlist ll= new linkedlist();
        ll.insertAtEnd(4);
        ll.insertAtEnd(5);
        ll.insertAtEnd(3);
        ll.display();
        //System.out.println();
        System.out.println("the size of linked list is: "+ll.size());
        ll.insertAtBegin(1);
        ll.display();
        ll.insertAt(2,7);
        ll.display();
        
        ll.insertAt(-1, 3);
        ll.display();
        // ll.display();
        // ll.insertAt(6, 1);
        // ll.display();
        // ll.insertAt(6, 2);
        // ll.display();
       System.out.println( ll.getAt(3));
        //ll.display();
        ll.deleteAt(1);
        ll.display();
        ll.getAt(2);
        
        

    }
}
