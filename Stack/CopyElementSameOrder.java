package Stack;

import java.util.Stack;

public class CopyElementSameOrder {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        System.out.println(st);
        Stack<Integer> rev = new Stack<>();
        while (!st.isEmpty()) {      //st.isEmpty()!=true
            rev.push(st.pop());
        }
        System.out.println(rev);


        Stack<Integer> newOriginal = new Stack<>();
        while (!rev.isEmpty()) {      //st.isEmpty()!=true
            newOriginal.push(rev.pop());
        }
        System.out.println(newOriginal);


    }
}

