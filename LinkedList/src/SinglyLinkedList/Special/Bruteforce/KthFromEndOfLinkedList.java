package SinglyLinkedList.Special.Bruteforce;

public class KthFromEndOfLinkedList {
    //kth from end means last se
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


        public int kthFromEnd(int k){
            Node temp = head;
            int length = 0;
            // Calculate length
            while (temp != null){
                temp = temp.next;
                length++;
            }
            // Validate k
            if (k <= 0 || k > length) {
                throw new IllegalArgumentException("Invalid value of k");
            }
            // Calculate index from beginning
            int kth = length-k;
            // Reset temp to head
            temp = head;
            // Traverse to the required index
            for(int i=0;i<kth;i++){
                temp = temp.next;
            }
            return temp.val;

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
        ll.insertAtEnd(10);   //idx - 0
        ll.insertAtEnd(20);   //idx - 1
        ll.insertAtEnd(30);   //idx - 2
        ll.insertAtEnd(40);   //idx - 3
        ll.insertAtEnd(50);   //idx - 4
        ll.insertAtEnd(60);   //idx - 5
        ll.display();
       int kthVal=  ll.kthFromEnd(2);
        System.out.println(kthVal);
    }
}
