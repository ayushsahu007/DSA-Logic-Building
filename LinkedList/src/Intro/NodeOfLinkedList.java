package Intro;

public class NodeOfLinkedList {

    public static void displatRecursive(Node head){
        if (head==null)return;
        System.out.println(head.val);
        displatRecursive(head.next);
    }
    public static void displatRecursiveReverse(Node head){
        if (head==null)return;
        displatRecursiveReverse(head.next);
        System.out.println(head.val);
    }
    public static void displayWhileLoop(Node head){
        Node temp = head;
        while (temp != null){
            System.out.println(temp.val + " ");
            temp = temp.next;
        }
    }

    public static void displayForLoop(Node head){
     for (Node temp = head;temp!=null;temp = temp.next){
         System.out.println(temp.val+ " ");
     }
    }
    public static void main(String[] args) {
        Node a = new Node(10);
      //  a.val = 10;
        Node b = new Node(20);
      //  b.val = 10;
        Node c = new Node(30);
      //  c.val = 10;
        Node d= new Node(40);
     //   d.val = 10;
        Node e = new Node(50);
      //  e.val = 10;
        //Connection
        System.out.println("--------------------------------");
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = null;
        System.out.println(a);
        System.out.println(a.val);
        System.out.println(a.next.val);//b
        System.out.println(a.next.next.val);//c
        System.out.println(a.next.next.next.val);//d
        System.out.println(a.next.next.next.next.val);//e

        System.out.println("///Using While Loop");
        displayWhileLoop(a);
        System.out.println("///Using For Loop");
        displayForLoop(a);
        System.out.println("//using recusion");
        displatRecursive(a);
        System.out.println("//using recusion reverse");
        displatRecursiveReverse(a);







    }
}
