package LLJAVA;

public class basics{
    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    static class LinkedList{
        Node head;
        void insertAtEnd(int value){
            Node newNode=new Node(value);
            if(head==null){
                head=newNode;  //null->3(head).
                return;
            }
            Node temp=head;
            while(temp.next!=null){
                temp=temp.next;    //3->4->5->6
            }
            temp.next=newNode;     //3->4->5->6(6.next==null) temp.next(6)=7
        }
        void insertAtBeg(int value){
            Node newNode=new Node(value);
            newNode.next=head;
            head=newNode;
        }
        void insertAtAnyPosition(int value,int pos){
            Node newNode=new Node(value);
            if(pos==1){
                newNode.next=head;
                head=newNode;
                return;
            }
            Node temp=head;
            for(int i=1;temp!=null && i<pos-1;i++){
                temp=temp.next;
            }
            if(temp==null) return;
            newNode.next=temp.next;
            temp.next=newNode;
        }
        void display(){
            Node temp=head;
            while(temp!=null){
                System.out.print(temp.data+" ");
                temp=temp.next;
            }
        }
    }
    public static void main(String[] args) {
            LinkedList list=new LinkedList();  //static nah dile ata access hove nah
            // list.insertAtEnd(10);
            // list.insertAtEnd(20);
            // list.insertAtEnd(30);
            // list.insertAtEnd(40);
            // list.insertAtBeg(1);
            // list.insertAtBeg(3);
            // list.insertAtBeg(5);
            // list.insertAtBeg(8);
            list.display();
        }
    
}