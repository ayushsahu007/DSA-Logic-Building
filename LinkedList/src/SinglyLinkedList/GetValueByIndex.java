package SinglyLinkedList;

public class GetValueByIndex {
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

        public int getValue(int idx){
            Node temp = head;
            for (int i = 0;i<idx;i++){
                temp = temp.next;
            }
            return temp.val;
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
      int value =   ll.getValue(3);
        System.out.println(value);


    }
}
