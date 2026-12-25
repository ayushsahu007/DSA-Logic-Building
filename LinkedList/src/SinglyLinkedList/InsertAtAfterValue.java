package SinglyLinkedList;


public class InsertAtAfterValue {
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
        public void insertAfterValue(int existingValue, int newValue) {

            Node temp = head;

            // Find existing value
            while (temp != null && temp.val != existingValue) {
                temp = temp.next;
            }

            // Value not found
            if (temp == null) {
                System.out.println("Value not found");
                return;
            }

            Node t = new Node(newValue);

            t.next = temp.next;
            temp.next = t;

            // Update tail
            if (temp == tail) {
                tail = t;
            }

            size++;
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
        ll.display();
        ll.insertAfterValue(20,25);
        ll.display();


    }
}
