import java.util.*;
import java.util.Map.Entry;

public class List_Inside_Map {
    public static void main(String[] args) {
        // Create a List of Maps
        List<Map<String, String>> listOfMaps = new ArrayList<>();

        // Add first map
        Map<String, String> map1 = new HashMap<>();
        map1.put("Name", "Alice");
        map1.put("Age", "30");
        listOfMaps.add(map1);

        // Add second map
        Map<String, String> map2 = new HashMap<>();
        map2.put("Name", "Bob");
        map2.put("Age", "25");
        listOfMaps.add(map2);

        // GET data from maps inside list
        for (Map<String, String> map : listOfMaps) {
            System.out.println("Name: " + map.get("Name") + ", Age: " + map.get("Age"));
        }

        // SET (update) data in a specific map
        listOfMaps.get(0).put("Age", "31"); // Update Alice's age

        // Add new key-value pair to second map
        listOfMaps.get(1).put("City", "London");

        // Print updated list
        System.out.println("\nAfter updates:");
        for (Map<String, String> map : listOfMaps) {
            System.out.println(map);
//            for(Entry<String, String> data:map.entrySet()) {
//            	System.out.println(data.getKey()+"value of this key is"+data.getValue());
//            }
        }
    }    
}