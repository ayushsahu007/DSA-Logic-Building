package SinglyLinkedList;

public class GetIndexByValue {
    public static class LinkedList{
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

        public int getIndex(int value){
            Node temp = head;
            int idx = 0;

            while (temp != null) {

                if (temp.val == value) {
                    return idx;
                }

                temp = temp.next;
                idx++;
            }
            return -1;
        }

    }

    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.insertAtEnd(10);   //idx - 0
        ll.insertAtEnd(20);   //idx - 1
        ll.insertAtEnd(30);   //idx - 2
        ll.insertAtEnd(40);   //idx - 3
        ll.insertAtEnd(50);   //idx - 4
        ll.insertAtEnd(60);   //idx - 5
        ll.display();
        int index=   ll.getIndex(50);
        System.out.println(index);


    }
}
