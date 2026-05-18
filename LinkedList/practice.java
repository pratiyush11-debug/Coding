Node headA,Node headB;
int sizeA=0;
int sizeB=0;
Node temp1=headA;
Node temp2=headB;
while(temp1!=null){
    temp1=temp1.next;
    sizeA++;
}
while(temp2!=null){
    temp2=temp2.next;
    sizeb++;
}
temp1=headA;
temp2=headb;
if(sizeA>sizeB){
    int steps=sizeA-sizeB;
    for(int i=1;i<=steps;i++){
        temp1=temp1.next;
    }
}else{
    if(sizeB>sizeA){
        int steps=sizeB-sizeA;
        for(int i=1;i<=steps;i++){
            temp2=temp2.next;
        }
    }

}
while(temp1!=temp2){
    temp1=temp1.next;
    temp2=temp2.next;
}
return temp1;


public class practice {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data= data;
        }
        public static class linkedlist{
            Node head= null;
            Node tail=null;
            void insertAtEnd(int val){
                Node temp = new Node(val);
                if(head==null){
                    head=temp;
                    tail=temp;
                }else{
                    tail.next=temp;
                    tail=temp;
                }
            }
            void insertAtBegin(int val){
                Node temp= new Node(val);
                if(head==null){
                    head=temp;
                    tail=temp;

                }
                else{
                    temp.next=head;
                    head=temp;
                }
            }
            void display(){
                Node temp=head;
                while(temp!=null){
                    System.out.print(temp.data+" ");
                    temp=temp.next;
                }
                System.out.println();

            }
            int size(){
                Node temp=head;
                while(temp!=null){
                    int count=0;
                    temp=temp.next;
                    count++;
                }
                return count;
            }
            void insertAt(int idx,int val){
                Node temp1= new Node(val);
                Node temp=head;
                if(idx<0 ||idx>size()){
                    System.out.println("wrong input");
                    return;
                }
                if(idx==0){
                    insertAtEnd(val);
                    return;
                }
                if(idx==size()){
                    insertAtBegin(val);
                    return;
                }
                for(int i=1;i<idx-1;i++){
                    temp=temp.next;
                }
                temp.next=temp1.next;
                temp.next=temp1;
            }
            
        
        
    }
    public static void main(String[] args) {
        
    }