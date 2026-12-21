package SinglyLinkedList;

public class DeleteAtEnd {
    public static class LinkdedList{
        Node head = null;
        Node tail = null;

        public void insertAtEnd(int val) {
            Node temp = new Node(val);

            if (tail == null) {
                head = temp;
                tail = temp;
            } else {
                tail.next = temp;
                tail = temp;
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
        public void deleteAtEnd(){
            if (head == null) {
                return;
            }

            if (head.next == null) {
                head = tail = null;
                return;
            }
            Node temp = head;
            while (temp.next.next != null){
                temp = temp.next;
            }
            temp.next = null;
            tail = temp;
        }
    }


    public static void main(String[] args) {
        LinkdedList ll = new LinkdedList();
        ll.insertAtEnd(10);
        ll.insertAtEnd(20);
        ll.insertAtEnd(30);
        ll.insertAtEnd(40);
        ll.insertAtEnd(50);
        ll.display();
        ll.deleteAtEnd();
        ll.display();

    }
}
