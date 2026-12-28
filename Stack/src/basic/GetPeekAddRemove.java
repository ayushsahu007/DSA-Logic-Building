package basic;

import java.util.Scanner;
import java.util.Stack;

public class GetPeekAddRemove {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        Stack<Integer> st2 = new Stack<>();

        Scanner sc = new Scanner(System.in);
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        //Get(2) means 30 that index value is 2 but in Stack positon is 3
        //Get value
        int idx = sc.nextInt();
        while (st.size()>=idx+1){
           st2.push(st.pop());
        }
        System.out.println(st.peek());

        while (st2.size()>0) {
            st.push(st2.pop());
        }

        //Add a value in using index
        int ix = sc.nextInt();
        int val = sc.nextInt();
        while (st.size()>=ix+1){
            st2.push(st.pop());
        }
        st.push(val);
        while (st2.size()>0){
            st.push(st2.pop());
        }
        System.out.println(st);

        //Remove  in using index;
        int i = sc.nextInt();
        while (st.size()>=i+1){
            st2.push(st.pop());
        }
            st2.pop();
        while (st2.size()>0){
            st.push(st2.pop());
        }
        System.out.println(st);


    }

}
