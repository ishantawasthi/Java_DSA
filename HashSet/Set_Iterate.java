package HashSet;

import java.util.HashSet;

public class Set_Iterate {
    public static void main(String[] args) {
        HashSet<Integer> set=new HashSet<>(); // interface
        set.add(10);
        set.add(20);
        set.add(30);
        set.add(40);
        set.add(50);

       // iterate on set
        for(int ele:set){
            System.out.print(ele+" ");
        }
        System.out.println();
    }
}
