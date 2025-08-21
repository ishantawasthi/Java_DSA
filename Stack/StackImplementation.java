package Stack;
import java.util.Stack;
public class StackImplementation {
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        System.out.println(st);
        System.out.println(st.pop());   // return value and also delete value fro, stack
        System.out.println(st);
        System.out.println( st.peek());
        System.out.println(st.size());//  peek return only topmost value

    }
}
