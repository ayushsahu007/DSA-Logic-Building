package SinglyLinkedList;

public class InsertAtHead {
    public static class LinkdedList{
        Node head = null;
        Node tail = null;

        public void insertAtHead(int val) {
            Node temp = new Node(val);

            if (head == null) {
                head = temp;
                tail = temp;
            } else {
                temp.next = head;
                head = temp;
            }
        }

        public void display() {
            if (head == null) return;
            Node temp = head;
            while (temp != null){
                System.out.print(temp.val+" ");
                temp = temp.next;
            }
            System.out.println();
        }
    }


    public static void main(String[] args) {
        LinkdedList ll = new LinkdedList();
        ll.insertAtHead(10);
        ll.insertAtHead(20);
        ll.insertAtHead(30);
        ll.display();
    }
}
