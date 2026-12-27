package basic;

import java.util.Stack;

public class BasicOfStacks {
    public static void main(String[] args) {
        Stack<String> st = new Stack<>();
        st.push("Khushi");
        st.push("Aditi");
        st.push("Diksha");
        st.push("Saloni");
        st.push("Priya");
        System.out.println(st.size());
        System.out.println(st); //Auxillary space = 0(n)

        st.pop(); //  remove Priya
        System.out.println(st);
        System.out.println(st.peek()); // Saloni
        System.out.println(st.pop()); // Saloni


    }
}
