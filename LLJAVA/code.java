package LLJAVA;
class Node{
    int data;
    Node prev,next;
    Node(int data){
        this.data=data;
    }
}
public class code{
    Node head;
    void insert(int data){
        Node newNode=new Node(data);
        if(head==null){
            head=newNode;
            return;
        }
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=newNode;
        newNode.prev=temp;
    }
    void display(){
        Node temp=head;
        while (temp!=null) {
            System.out.println(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        code li=new code();
        li.insert(1);
        li.insert(2);
        li.insert(3);
        li.display();
    }
}
