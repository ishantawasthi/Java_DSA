package Heap_PriorityQueue;

import java.util.Collections;
import java.util.PriorityQueue;

public class MaxheapBasics {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());  // change acc to minHeap
        pq.add(2);
        System.out.println(pq+" "+pq.peek());
        pq.add(10);
        System.out.println(pq+" "+pq.peek());
        pq.add(1);
        pq.remove();
        System.out.println(pq+" "+pq.peek());
        pq.add(-34);
        System.out.println(pq+" "+pq.peek());
        pq.add(0);
        System.out.println(pq+" "+pq.peek());
    }
}
