package SinglyLinkedList;

public class SinglyLinkedList {
    public static class LinkedList{
        Node head = null;
        Node tail = null;

        public void insertAtHead(int val){
            Node temp = new Node(val);

            if (head==null){
                head = temp;
                tail = temp;
            }else {
                temp.next = head;
                head = temp;
            }

        }


        public void insertAtTail(int val){
            Node temp = new Node(val);

            if (tail==null){
                head = temp;
                tail=temp;
            }else {
                tail.next = temp;
                tail = temp;
            }
        }

        public void insertAtIndex(int idx,int val){
            if (idx<0){
                return;
            }
            Node t = new Node(val);
            if (idx==0){
                t.next = head;
                head = t;

                if (tail==null){
                    tail = t;
                }
            }  else {
                Node temp = head;

                for (int i = 0; i < idx - 1; i++) {
                    temp = temp.next;
                }
                t.next = temp.next;
                temp.next = t;
            }

        }
        public int size() {
            Node temp = head;
            int size = 0;

            while (temp != null){
                temp = temp.next;
                size++;
            }
            return size;
        }

        public void display(){
            Node temp = head;
            while (temp!=null){
                System.out.println(temp.val);
                temp = temp.next;
            }
        }



    }
    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.insertAtTail(10);
        ll.insertAtTail(20);
        ll.insertAtTail(30);
        ll.insertAtTail(40);
        ll.display();


    }
}
