package src;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class TestMap {
    public static void main(String[] args) {
        Map<String, Integer> hashMap = new HashMap<>();
        hashMap.put("Smith", 30);
        hashMap.put("John", 43);
        hashMap.put("Nathan", 25);
        hashMap.put("James", 19);

        System.out.println("Display entries in hashMao: ");
        System.out.println(hashMap + "\n");

        Map<String, Integer> treeMap = new TreeMap<>(hashMap);
        System.out.println("Display entries in ascending order of keys: ");
        System.out.println(treeMap);

        Map<String, Integer> linkedHashMap = new LinkedHashMap<>(16, 0.75f, true);
        linkedHashMap.put("Smith", 30);
        linkedHashMap.put("John", 43);
        linkedHashMap.put("Nathan", 25);
        linkedHashMap.put("James", 19);

        System.out.println("\nThe age of " + "James is " + linkedHashMap.get("James"));

    }
}
