public class DiaplayNode_2 {
    //displaying recursively
    public static void DisplayRecursivly(Node head){
        if(head == null) return;
        System.out.print(head.data +" ");
        DisplayRecursivly(head.next);
    }
    //display reverse using recursion
    public static void Reverse(Node head){
        if(head==null)return;
        Reverse(head.next);
        System.out.print(head.data + " ");
    }
    
        public static void display(Node head){
            Node temp=head;
            while(temp!=null){
                System.out.print(temp.data+" ");
                temp=temp.next;
            }

        }
        public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;

        }
    }
    public static void main(String[] args) {
        Node a=new Node(5);
        Node b=new Node(10);
        Node c= new Node(15);
        a.next=b;
        b.next=c;
        display(a);
        System.out.println();
        DisplayRecursivly(a);
        System.out.println();
        Reverse(a);
        
    
        
    }
    
}
