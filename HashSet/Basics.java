package HashSet;

import java.util.HashSet;

public class Basics {
    public static void main(String[] args) {
        HashSet<Integer> set=new HashSet<>(); // interface

        // insert
        set.add(10);
        set.add(20);
        set.add(30);
        // size
        System.out.println(set.size());
        set.add(40);
        set.add(50);
        //  search   -  true/false  --O(1)
        System.out.println(set.contains(100));
        set.add(100);
        System.out.println(set.contains(100));

        System.out.println(set);
         set.remove(100);
        System.out.println(set+" "+set.size());

          Object[] arr=set.toArray();
        for (int i = 0; i <arr.length ; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();


    }

}
