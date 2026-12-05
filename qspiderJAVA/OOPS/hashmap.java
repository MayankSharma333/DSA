package qspiderJAVA.OOPS;

import java.util.ArrayList;
import java.util.HashMap;

public class hashmap {
    public static void main(String[] args) {

        HashMap<Integer, String> map = new HashMap<>();

        map.put(1, "Java");
        map.put(2, "Spring");
        map.put(3, "Hibernate");

        ArrayList<Integer> keys = new ArrayList<>(map.keySet());

        for (int i = 0; i < keys.size(); i++) {
            System.out.println(keys.get(i));
        }
    }
}
