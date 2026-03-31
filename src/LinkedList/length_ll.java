package LinkedList;
public class length_ll{
   static class Node{
       int data;
       Node next;
       Node(int data){
           this.data=data;
           this.next=null;
       }

   }
   public static int Length(Node head ){
       int count = 0 ;
        while (head != null){
            count ++;
            head = head.next;

        }
        return count;

   }

    public static void main(String[] args) {
        Node head = new Node(10);
        head.next= new Node(20);
        head.next.next= new Node(30);
        System.out.println("Length of Linked List :" + Length(head));

    }


}
