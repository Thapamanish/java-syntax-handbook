import java.util.*;
import java.util.stream.Collectors;

public class HashMapHashSetOperations {
    public static void main(String[] args) {
        
        // ============ HASHMAP CREATION & INITIALIZATION ============
        
        // Method 1: Empty HashMap
        HashMap<String, Integer> map1 = new HashMap<>();
        Map<String, Integer> map2 = new HashMap<>();  // Preferred (interface)
        
        // Method 2: With initial capacity and load factor
        Map<String, Integer> map3 = new HashMap<>(16, 0.75f);  // Default values shown
        
        // Method 3: From existing map
        Map<String, Integer> original = new HashMap<>();
        original.put("apple", 5);
        Map<String, Integer> copy = new HashMap<>(original);
        
        // Method 4: Initialize with values (Java 9+)
        Map<String, Integer> map4 = Map.of("a", 1, "b", 2, "c", 3);  // Immutable!
        
        // Method 5: Mutable initialization (older versions)
        Map<String, Integer> map5 = new HashMap<String, Integer>() {{
            put("x", 10);
            put("y", 20);
            put("z", 30);
        }};
        
        // ============ BASIC HASHMAP OPERATIONS ============
        
        Map<String, Integer> scores = new HashMap<>();
        
        // PUT (add/update key-value pair)
        scores.put("Alice", 95);     // {Alice=95}
        scores.put("Bob", 87);       // {Alice=95, Bob=87}
        scores.put("Alice", 98);     // {Alice=98, Bob=87} - overwrites Alice
        
        // PUT IF ABSENT (only add if key doesn't exist)
        scores.putIfAbsent("Charlie", 92);  // {Alice=98, Bob=87, Charlie=92}
        scores.putIfAbsent("Alice", 99);    // No change, Alice already exists
        
        // PUT ALL (from another map)
        Map<String, Integer> moreScores = Map.of("David", 91, "Eve", 89);
        scores.putAll(moreScores);
        
        // GET (retrieve value by key)
        Integer aliceScore = scores.get("Alice");     // 98
        Integer unknownScore = scores.get("Unknown"); // null (key doesn't exist)
        
        // GET OR DEFAULT (safe get with fallback)
        int safeScore = scores.getOrDefault("Unknown", 0);  // Returns 0 if key missing
        
        // SIZE AND EMPTY CHECK
        System.out.println("Size: " + scores.size());      // 5
        System.out.println("Is empty: " + scores.isEmpty()); // false
        
        // ============ CHECKING KEYS AND VALUES ============
        
        // CHECK IF KEY EXISTS
        boolean hasAlice = scores.containsKey("Alice");    // true
        boolean hasUnknown = scores.containsKey("Unknown"); // false
        
        // CHECK IF VALUE EXISTS
        boolean hasScore95 = scores.containsValue(95);     // false (Alice now has 98)
        boolean hasScore98 = scores.containsValue(98);     // true
        
        // ============ REMOVING FROM HASHMAP ============
        
        // REMOVE BY KEY
        Integer removedScore = scores.remove("Bob");       // Returns 87, removes Bob
        Integer notRemoved = scores.remove("Unknown");     // Returns null
        
        // REMOVE ONLY IF KEY-VALUE MATCH
        boolean removed1 = scores.remove("Alice", 98);     // true - removes Alice
        boolean removed2 = scores.remove("Charlie", 99);   // false - Charlie has 92, not 99
        
        // CLEAR ALL
        // scores.clear();  // Empties the entire map
        
        // ============ ITERATING HASHMAP ============
        
        Map<String, Integer> grades = Map.of("Math", 90, "Science", 85, "English", 92);
        
        // Method 1: Iterate over keys
        for(String subject : grades.keySet()) {
            System.out.println(subject + ": " + grades.get(subject));
        }
        
        // Method 2: Iterate over values
        for(Integer grade : grades.values()) {
            System.out.println("Grade: " + grade);
        }
        
        // Method 3: Iterate over entries (key-value pairs) - MOST COMMON
        for(Map.Entry<String, Integer> entry : grades.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
        
        // Method 4: Using streams (Java 8+)
        grades.entrySet().stream()
              .forEach(entry -> System.out.println(entry.getKey() + ": " + entry.getValue()));
        
        // Method 5: Using forEach with lambda
        grades.forEach((subject, grade) -> System.out.println(subject + ": " + grade));
        
        // ============ ADVANCED HASHMAP OPERATIONS ============
        
        Map<String, Integer> inventory = new HashMap<>();
        inventory.put("apples", 10);
        inventory.put("bananas", 5);
        
        // COMPUTE (update value based on current value)
        inventory.compute("apples", (key, val) -> val == null ? 1 : val + 3);  // apples: 13
        inventory.compute("oranges", (key, val) -> val == null ? 1 : val + 3); // oranges: 1
        
        // COMPUTE IF ABSENT (only if key missing)
        inventory.computeIfAbsent("grapes", key -> 7);  // grapes: 7
        inventory.computeIfAbsent("apples", key -> 100); // apples still 13 (not changed)
        
        // COMPUTE IF PRESENT (only if key exists)
        inventory.computeIfPresent("bananas", (key, val) -> val * 2);  // bananas: 10
        inventory.computeIfPresent("mangoes", (key, val) -> val * 2);  // no change (key missing)
        
        // MERGE (combine values)
        inventory.merge("apples", 5, Integer::sum);     // apples: 18 (13 + 5)
        inventory.merge("kiwis", 3, Integer::sum);      // kiwis: 3 (new key)
        
        // ============ HASHSET CREATION & INITIALIZATION ============
        
        // Method 1: Empty HashSet
        HashSet<String> set1 = new HashSet<>();
        Set<String> set2 = new HashSet<>();  // Preferred (interface)
        
        // Method 2: From existing collection
        List<String> list = Arrays.asList("apple", "banana", "apple", "cherry");
        Set<String> set3 = new HashSet<>(list);  // Removes duplicates: {apple, banana, cherry}
        
        // Method 3: Initialize with values
        Set<String> set4 = Set.of("red", "green", "blue");  // Immutable (Java 9+)
        
        // Method 4: Mutable initialization
        Set<String> set5 = new HashSet<String>() {{
            add("x");
            add("y");
            add("z");
        }};
        
        // ============ BASIC HASHSET OPERATIONS ============
        
        Set<String> colors = new HashSet<>();
        
        // ADD ELEMENTS
        boolean added1 = colors.add("red");      // true, added successfully
        boolean added2 = colors.add("blue");     // true
        boolean added3 = colors.add("red");      // false, already exists (no duplicates!)
        
        // ADD ALL (from collection)
        colors.addAll(Arrays.asList("green", "yellow", "blue"));  // blue ignored (duplicate)
        
        // SIZE AND EMPTY CHECK
        System.out.println("Set size: " + colors.size());      // 4
        System.out.println("Is empty: " + colors.isEmpty());   // false
        
        // CONTAINS (check membership)
        boolean hasRed = colors.contains("red");      // true
        boolean hasPurple = colors.contains("purple"); // false
        
        // CONTAINS ALL
        boolean hasAll = colors.containsAll(Arrays.asList("red", "blue")); // true
        
        // ============ REMOVING FROM HASHSET ============
        
        // REMOVE ELEMENT
        boolean removed = colors.remove("yellow");    // true, removed
        boolean notRemoved = colors.remove("purple"); // false, wasn't there
        
        // REMOVE ALL (intersection removal)
        colors.removeAll(Arrays.asList("red", "purple")); // Removes red, purple ignored
        
        // RETAIN ONLY (keep only specified elements)
        colors.retainAll(Arrays.asList("blue", "green", "orange")); // Keeps blue, green only
        
        // CLEAR ALL
        // colors.clear();  // Empties the set
        
        // ============ SET OPERATIONS ============
        
        Set<Integer> set_a = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5));
        Set<Integer> set_b = new HashSet<>(Arrays.asList(4, 5, 6, 7, 8));
        
        // UNION (combine sets)
        Set<Integer> union = new HashSet<>(set_a);
        union.addAll(set_b);  // {1, 2, 3, 4, 5, 6, 7, 8}
        
        // INTERSECTION (common elements)
        Set<Integer> intersection = new HashSet<>(set_a);
        intersection.retainAll(set_b);  // {4, 5}
        
        // DIFFERENCE (elements in A but not in B)
        Set<Integer> difference = new HashSet<>(set_a);
        difference.removeAll(set_b);  // {1, 2, 3}
        
        // ============ ITERATING HASHSET ============
        
        Set<String> fruits = Set.of("apple", "banana", "cherry");
        
        // Method 1: Enhanced for loop
        for(String fruit : fruits) {
            System.out.println(fruit);
        }
        
        // Method 2: Iterator
        Iterator<String> it = fruits.iterator();
        while(it.hasNext()) {
            System.out.println(it.next());
        }
        
        // Method 3: Streams
        fruits.stream().forEach(System.out::println);
        
        // ============ COMMON DSA PATTERNS ============
        
        // Pattern 1: Frequency counting with HashMap
        String text = "programming";
        Map<Character, Integer> charFreq = new HashMap<>();
        for(char c : text.toCharArray()) {
            charFreq.put(c, charFreq.getOrDefault(c, 0) + 1);
        }
        // Result: {p=1, r=2, o=1, g=2, a=1, m=2, i=1, n=1}
        
        // Pattern 2: Finding duplicates with HashSet
        int[] nums = {1, 2, 3, 2, 4, 3, 5};
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new HashSet<>();
        for(int num : nums) {
            if(!seen.add(num)) {  // add() returns false if already exists
                duplicates.add(num);
            }
        }
        // duplicates: {2, 3}
        
        // Pattern 3: Two Sum pattern with HashMap
        int[] array = {2, 7, 11, 15};
        int target = 9;
        Map<Integer, Integer> numToIndex = new HashMap<>();
        for(int i = 0; i < array.length; i++) {
            int complement = target - array[i];
            if(numToIndex.containsKey(complement)) {
                System.out.println("Indices: " + numToIndex.get(complement) + ", " + i);
                break;
            }
            numToIndex.put(array[i], i);
        }
        
        // Pattern 4: Group anagrams
        String[] words = {"eat", "tea", "tan", "ate", "nat", "bat"};
        Map<String, List<String>> anagramGroups = new HashMap<>();
        for(String word : words) {
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String sorted = new String(chars);
            
            anagramGroups.computeIfAbsent(sorted, k -> new ArrayList<>()).add(word);
        }
        
        // ============ PERFORMANCE & WHEN TO USE ============
        
        // HashMap vs TreeMap vs LinkedHashMap:
        // HashMap: O(1) average, no ordering, allows null key/values
        // TreeMap: O(log n), sorted by key, no null keys
        // LinkedHashMap: O(1) average, maintains insertion order
        
        // HashSet vs TreeSet vs LinkedHashSet:
        // HashSet: O(1) average, no ordering, allows null
        // TreeSet: O(log n), sorted, no null
        // LinkedHashSet: O(1) average, maintains insertion order
        
        // ============ COMMON MISTAKES ============
        
        // MISTAKE 1: Assuming HashMap maintains order
        Map<Integer, String> orderTest = new HashMap<>();
        orderTest.put(3, "three");
        orderTest.put(1, "one");
        orderTest.put(2, "two");
        // DON'T assume 1,2,3 order! Use LinkedHashMap or TreeMap for ordering
        
        // MISTAKE 2: Modifying map/set while iterating
        Set<Integer> numbers = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5));
        // BAD:
        // for(Integer num : numbers) {
        //     if(num % 2 == 0) numbers.remove(num); // ConcurrentModificationException!
        // }
        
        // GOOD: Use iterator or removeIf
        numbers.removeIf(num -> num % 2 == 0);
        
        // MISTAKE 3: Using mutable objects as keys without proper equals/hashCode
        // This can lead to "lost" keys if the object is modified after insertion
    }
}