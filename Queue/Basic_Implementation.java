package Queue;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;

public class Basic_Implementation {
    public static void main(String[] args) {
      //  Queue<Integer>  queue=new Queue<>()  ;    Queue is Abstract Data structure it can not be direct initiated

        Queue<Integer>  queue=new ArrayDeque<> () ;
        Queue<Integer>  que=new LinkedList<>() ;

         que.add(1);
         que.add(2);
         que.add(3);
         que.add(4);
         que.add(5);
         que.add(6);

        System.out.println(que);
        que.remove();
        System.out.println(que);
        System.out.println(que.peek());
        System.out.println(que.size());
        System.out.println(que.isEmpty());

    }

}
