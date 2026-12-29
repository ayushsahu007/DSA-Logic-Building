package basic.Imple;

public class LLImplementationOfStack {
    public static void main(String[] args) {
        MyStack st = new MyStack();
        st.push(10); //Bottom
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        st.display();
        System.out.println(st.peek());
    }
}
