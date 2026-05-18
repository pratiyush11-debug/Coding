import java.util.*;
public class Node_1{
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;

        }
    }
    public static void main(String[] args) {
        Node a= new Node(5);
        //System.out.println(a.next);//null
         Node b= new Node(10);
          Node c= new Node(15);
           Node d= new Node(35);
            Node e= new Node(25);
             a.next=b;//a->b
             b.next=c;//a->b->c
             c.next=d;//a->b->c->d
             d.next=e;//a->b->c->d->e
            // System.out.println(b.data);
            // System.out.println(e.next);

            //printing list using loop
            Node temp=a;
            while(temp!=null){
                System.out.print(temp.data + " ");
                temp=temp.next;
            }

            // System.out.println(a.next);//Node_1$Node@251a69d7
            // System.out.println(b);
        
    }

}