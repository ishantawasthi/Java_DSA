package Stack;
import java.util.*;




public class ReversedStack {
    static void reversed(Stack<Integer> st){
        if(st.isEmpty())  return;
        int top=  st.pop();
        System.out.print(top+" ");

        reversed(st);
//        st.push(top);
//        System.out.println(st);

    }
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        System.out.println(st);
 //       Stack<Integer> rev=new Stack<>();
//        while(!st.isEmpty()){      //st.isEmpty()!=true
//            rev.push(st.pop());
//        }
//        System.out.println(rev);
        reversed(st);

    }
}
