package LLJAVA;

public class practise {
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
        void insertAtEnd(int val){
            Node newNode=new Node(val);
            if(head==null){
                head=newNode;
                return;
            }
            Node temp=head;
            while(temp.next!=null){
                temp=temp.next;
            }
            temp.next=newNode;
        }
        void insertAtBeg(int value){
            Node newNode=new Node(value);
            newNode.next=head;
            head=newNode;
        }
        void insertAtAnyPosition(int val,int pos){
            Node newNode=new Node(val);
            if(pos==1){
                newNode.next=head;
                head=newNode;
                return;
            }
            Node temp=head;
            for(int i=1;i<pos-1 && temp!=null;i++){
                temp=temp.next;
            }
            if(temp==null) return;
            newNode.next=temp.next;
            temp.next=newNode;
        }

        void delete(int idx){
            if(idx==0){
                head=head.next;
            }
            Node temp=head;
            for(int i=1;i<=idx-1;i++){
                temp=temp.next;
            }
            temp.next=temp.next.next;
        }

        void search(int val){
            Node temp=head;
            while(true){
                if(temp.data==val){
                    System.out.println("Yes found");
                    return;
                }
                temp=temp.next;
            }
        }

        void dlt(int val){   //it work
            Node temp=head;
            while(temp.next!=null){
                if(temp.next.data==val){
                    temp.next=temp.next.next;
                    return;
                }
                temp=temp.next;
            }
        }

        int getEle(int idx){
            Node temp=head;
            for(int i=1;i<=idx;i++){
                temp=temp.next;
            }
            return temp.data;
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
        LinkedList li=new LinkedList();
        li.insertAtEnd(1);
        li.insertAtEnd(2);
        li.insertAtEnd(3);
        li.insertAtEnd(4);
        li.display();
        System.out.println();
        li.insertAtBeg(30);
        li.display();
        System.out.println();
        li.insertAtEnd(50);
        li.display();
        System.out.println();
        li.insertAtAnyPosition(99, 7); //It work for everywhere
        li.display();
        System.out.println();
        System.out.println(li.getEle(4));
        li.dlt(99);
        li.display();
        System.out.println();
        li.search(1);
    }
}
