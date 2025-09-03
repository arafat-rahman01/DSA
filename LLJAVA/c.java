package LLJAVA;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        next = null;
    }
}

public class c {
    Node head = null, tail = null;

    // Insert at end
    void insert(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
            tail.next = head;  // circle
        } else {
            tail.next = newNode;
            tail = newNode;
            tail.next = head;  // maintain circular link
        }
    }

    // Display the circular list
    void display() {
        if (head == null) return;

        Node temp = head;
        System.out.print("Circular List: ");
        do {
            System.out.print(temp.data + " ");
            temp = temp.next;
        } while (temp != head);
        System.out.println();
    }

    public static void main(String[] args) {
        c cll = new c();
        cll.insert(10);
        cll.insert(20);
        cll.insert(30);

        cll.display();
    }
}
