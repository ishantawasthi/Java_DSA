package HashMaps;

import java.util.HashMap;

public class BasicsMaps {
    public static void main(String[] args) {

        HashMap<String,Integer> map=new HashMap<>();
        map.put("Raghav",15);
        map.put("Ram",19);
        map.put("Ravi",25);
        map.put("Ramesh",18);
        map.put("Ranveer",16);
        System.out.println(map);
        map.put("Harish",89);

       map.remove("Raghav");
        System.out.println(map);
        System.out.println(  map.get("Ram"));

    }
}
