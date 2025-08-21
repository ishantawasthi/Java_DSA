package Queue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Reverse_K_Element {

    public Queue<Integer> modifyQueue(Queue<Integer> q, int k) {

        Stack<Integer> st = new Stack<>();
        int n = q.size() - k;

        while (k-- > 0) {
            int a = q.peek();
            q.poll();
            st.push(a);
        }
        while ((!st.isEmpty())) {
            int a = st.peek();
            st.pop();
            q.add(a);
        }
        for (int i = 0; i < n; i++) {
            int a = q.peek();
            q.poll();
            q.add(a);
        }

        return q;
    }

    public static void main(String[] args) {

        Reverse_K_Element rev = new Reverse_K_Element();
        Queue<Integer> q = new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);

        Queue<Integer> newqueue = rev.modifyQueue(q,3);
        System.out.println(newqueue);
    }


}