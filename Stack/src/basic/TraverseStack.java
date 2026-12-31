package basic;

import java.util.Stack;

public class TraverseStack {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        Stack<Integer> st2 = new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        st.push(60);
        st.push(70);
        st.push(80);
        //Travers this is Reverse Order
        while (st.size()>0){
            //here st stack is empty
            int t = st.pop();
            System.out.println(t);
            //again insert in another stack in
            st2.push(t);
        }
        //Insertion order is maintain
        while (st2.size()>0){
            st.push(st2.pop());
        }
        System.out.println(st);
    }
}
