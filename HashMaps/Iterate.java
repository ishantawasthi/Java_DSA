package HashMaps;

import java.util.HashMap;

public class Iterate {
    public static void main(String[] args) {


        HashMap<String,Integer> map=new HashMap<>();
        map.put("Raghav",15);
        map.put("Ram",19);
        map.put("Ravi",25);
        map.put("Ramesh",18);
        map.put("Ranveer",16);

        for(String key : map.keySet()){
            int val=map.get(key);
            System.out.println(key+" "+val);
        }


    }
}
