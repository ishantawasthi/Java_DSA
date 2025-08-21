package Queue;

import java.util.LinkedList;
import java.util.Queue;

public class RemoveEvenIndexEmlement {
  static Queue<Integer> que;
  static Queue<Integer> Que2;

  static void removeEven(){
    Que2=new LinkedList<>();
    while(!que.isEmpty()){
        que.remove();
        if(!que.isEmpty()){
            Que2.add(que.remove());
        }
    }
     que=Que2;
  }

    public static void main(String[] args) {
        que=new LinkedList<>();
        que.add(10);
        que.add(20);
        que.add(30);
        que.add(40);
        que.add(50);
        removeEven();
        System.out.println(que);



    }
}
