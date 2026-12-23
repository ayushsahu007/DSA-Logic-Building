package SinglyLinkedList;


public class DeleteByValue {
    public static class LinkedList {
        Node head = null;
        Node tail = null;
        int size;


        public void insertAtEnd(int val) {
            Node temp = new Node(val);

            if (tail == null) {
                head = temp;
                tail = temp;
            } else {
                tail.next = temp;
                tail = temp;
            }
            size++;
        }
        public void deleteByValue(int value) {

            if (head == null) return;

            if (head.val == value) {
                head = head.next;
                size--;
                if (head == null) tail = null;
                return;
            }

            Node temp = head;

            while (temp.next != null) {
                if (temp.next.val == value) {
                    temp.next = temp.next.next;

                    if (temp.next == null) tail = temp;

                    size--;
                    return;
                }
                temp = temp.next;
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
        LinkedList ll = new LinkedList();
        ll.insertAtEnd(10);
        ll.insertAtEnd(20);
        ll.insertAtEnd(30);
        ll.insertAtEnd(40);

        ll.display();
        ll.deleteByValue(20);
        ll.display();
    }
}
