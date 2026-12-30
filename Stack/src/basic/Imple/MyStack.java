package basic.Imple;

public class MyStack {
    Node head;
    int len;
    int peek(){
        if (head==null){
            System.out.println("Stack is Empty");
            return -1;
        }
        return head.val;
    }

     int pop(){// deleteHead
        if (size()==0){
            System.out.println("Stack is Empty");
            return -1;
        }
        int x = head.val;
        head = head.next;
        return x;
    }

    void push(int ele){//addAtHead
        Node temp = new Node(ele);
        if (size()==0){
            head = temp;
        }else {
            temp.next = head;
            head = temp;
        }
        len++;
    }

    int size(){
        return len;
    }

    void display(){
        Node temp = head;
        while (temp!=null){
            System.out.println(temp.val);
            temp = temp.next;
        }
        System.out.println();
    }

}
