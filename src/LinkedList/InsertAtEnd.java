package LinkedList;

public class InsertAtEnd {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static Node head = null;
    static Node tail = null;
    
    public static void insertAtEnd(int data) {
        Node temp = new Node(data);

        if (head == null) {

            head = tail = temp;
        } else {

            tail.next = temp;
            tail = temp;
        }
    }
    public static void printList() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        insertAtEnd(10);
        insertAtEnd(20);
        insertAtEnd(30);
        insertAtEnd(40);

        printList();
    }
}
