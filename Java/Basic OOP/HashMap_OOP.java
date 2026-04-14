import java.util.HashMap;
// HashMap : A HashMap is a part of Java's collection framework and is used to store data in key-value pairs. It allows for fast retrieval of values based on their keys.
// HashMap: Key/value 
public class HashMap_OOP {
    public static void main(String[] args)
    {
        HashMap<String, Integer> map = new HashMap<>();

        // Adding key-value pairs to the HashMap
        map.put("Abdulrahman", 2004);
        map.put("Rami", 1972);
        map.put("Tahoe", 2010);
        map.put("Rav4", 2015);
        map.put("Corolla", 2018);
        map.put("Abdulbari", 2000);
        map.put("Barghouth", 1998);
        map.put("Abdulkareem", 2006);
//----------------------------------------------
        System.out.println("Initial HashMap: " + map);
        System.out.println("Size of HashMap: " + map.size());
        System.out.println("The year of birthday of my father is "+map.get("Rami")); // Retrieving value by key
        System.out.println("The year of birthday of my old car is "+map.get("Tahoe")); // Retrieving value by key
        System.out.println("After replacing Abdulbari: " +map.replace("Abdulbari",1931));
        System.out.println("Is the HashMap empty? " + map.isEmpty()); // Checking if the HashMap is empty
        map.remove("Tahoe"); // Removing a key-value pair
        System.out.println("After removing Tahoe: " + map);
        map.clear(); // Clearing the HashMap
        System.out.println("After clearing the HashMap: " + map);
        System.out.println("Is the HashMap empty after clearing? " + map.isEmpty()); // Checking if the HashMap is empty after clearing

    }
    
}
