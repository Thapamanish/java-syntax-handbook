import java.util.*;
import java.util.stream.Collectors;

public class ArrayListOperations {
    public static void main(String[] args) {
        // ============ ARRAYLIST CREATION & INITIALIZATION ============
        
        // Method 1: Empty ArrayList
        ArrayList<Integer> list1 = new ArrayList<>();
        List<Integer> list2 = new ArrayList<>();  // Preferred (interface type)
        
        // Method 2: With initial capacity (optimization)
        ArrayList<Integer> list3 = new ArrayList<>(100);  // Space for 100 elements
        
        // Method 3: From existing collection
        List<Integer> list4 = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        
        // Method 4: Using Collections.nCopies (repeated elements)
        List<Integer> list5 = new ArrayList<>(Collections.nCopies(5, 0));  // [0,0,0,0,0]
        
        // Method 5: From array
        Integer[] arr = {1, 2, 3, 4, 5};
        List<Integer> list6 = new ArrayList<>(Arrays.asList(arr));
        
        // ============ BASIC OPERATIONS ============
        
        List<Integer> nums = new ArrayList<>();
        
        // ADD ELEMENTS
        nums.add(10);           // [10] - add to end
        nums.add(20);           // [10, 20]
        nums.add(1, 15);        // [10, 15, 20] - add at index 1
        
        // ADD ALL (from collection)
        nums.addAll(Arrays.asList(30, 40));     // [10, 15, 20, 30, 40]
        nums.addAll(2, Arrays.asList(25, 26));  // [10, 15, 25, 26, 20, 30, 40] - at index 2
        
        // ACCESS ELEMENTS
        int first = nums.get(0);              // 10 - get element at index
        int last = nums.get(nums.size() - 1); // 40 - last element
        
        // SIZE (not length!)
        System.out.println("Size: " + nums.size());  // 7
        
        // CHECK IF EMPTY
        System.out.println("Is empty: " + nums.isEmpty());  // false
        
        // ============ MODIFICATION OPERATIONS ============
        
        List<String> words = new ArrayList<>(Arrays.asList("apple", "banana", "cherry"));
        
        // SET (replace element at index)
        words.set(1, "blueberry");  // ["apple", "blueberry", "cherry"]
        
        // REMOVE BY INDEX
        String removed1 = words.remove(0);  // returns "apple", list becomes ["blueberry", "cherry"]
        
        // REMOVE BY VALUE (first occurrence)
        boolean removed2 = words.remove("cherry");  // returns true, list becomes ["blueberry"]
        
        // REMOVE ALL
        words.addAll(Arrays.asList("apple", "banana", "apple"));  // ["blueberry", "apple", "banana", "apple"]
        words.removeAll(Arrays.asList("apple"));  // ["blueberry", "banana"]
        
        // RETAIN ONLY (keep only specified elements)
        words.addAll(Arrays.asList("apple", "cherry"));  // ["blueberry", "banana", "apple", "cherry"]
        words.retainAll(Arrays.asList("apple", "banana"));  // ["banana", "apple"]
        
        // CLEAR ALL
        words.clear();  // []
        
        // ============ SEARCH & CONTAINS ============
        
        List<Integer> numbers = Arrays.asList(5, 2, 8, 2, 9, 1);
        
        // CONTAINS
        System.out.println(numbers.contains(8));     // true
        System.out.println(numbers.contains(99));    // false
        
        // CONTAINS ALL
        System.out.println(numbers.containsAll(Arrays.asList(2, 8)));  // true
        
        // FIND INDEX
        int index1 = numbers.indexOf(2);      // 1 (first occurrence)
        int index2 = numbers.lastIndexOf(2);  // 3 (last occurrence)
        int notFound = numbers.indexOf(99);   // -1 (not found)
        
        // ============ SORTING & ORDERING ============
        
        List<Integer> unsorted = new ArrayList<>(Arrays.asList(5, 2, 8, 1, 9));
        
        // SORT IN PLACE (modifies original list)
        Collections.sort(unsorted);  // [1, 2, 5, 8, 9]
        
        // SORT WITH CUSTOM COMPARATOR
        Collections.sort(unsorted, Collections.reverseOrder());  // [9, 8, 5, 2, 1]
        
        // Using lambda for custom sorting
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David");
        Collections.sort(names, (a, b) -> a.length() - b.length());  // Sort by length
        
        // SHUFFLE
        Collections.shuffle(unsorted);  // Random order
        
        // REVERSE
        Collections.reverse(unsorted);  // Reverse current order
        
        // ============ CONVERSION OPERATIONS ============
        
        List<Integer> original = Arrays.asList(1, 2, 3, 4, 5);
        
        // TO ARRAY
        Integer[] array1 = original.toArray(new Integer[0]);  // Preferred way
        Object[] array2 = original.toArray();  // Returns Object[], need casting
        
        // For primitive arrays (int[])
        int[] primitiveArray = original.stream().mapToInt(Integer::intValue).toArray();
        
        // TO STRING
        System.out.println(original.toString());  // [1, 2, 3, 4, 5]
        
        // JOIN TO STRING (like Python join)
        String joined = original.stream().map(String::valueOf).collect(Collectors.joining(", "));
        // Result: "1, 2, 3, 4, 5"
        
        // ============ SUBLISTS & COPYING ============
        
        List<Integer> master = Arrays.asList(0, 1, 2, 3, 4, 5, 6, 7, 8, 9);
        
        // SUBLIST (view of original, not a copy!)
        List<Integer> subView = master.subList(2, 6);  // [2, 3, 4, 5]
        // WARNING: Changes to subView affect master!
        
        // COPY TO NEW LIST
        List<Integer> copy1 = new ArrayList<>(master);  // Shallow copy
        List<Integer> copy2 = master.stream().collect(Collectors.toList());  // Using streams
        
        // ============ ITERATING ARRAYLIST ============
        
        List<String> items = Arrays.asList("a", "b", "c", "d");
        
        // Method 1: Enhanced for loop (most common)
        for(String item : items) {
            System.out.println(item);
        }
        
        // Method 2: Traditional for loop (when you need index)
        for(int i = 0; i < items.size(); i++) {
            System.out.println(i + ": " + items.get(i));
        }
        
        // Method 3: Iterator
        Iterator<String> it = items.iterator();
        while(it.hasNext()) {
            System.out.println(it.next());
        }
        
        // Method 4: Streams (functional approach)
        items.stream().forEach(System.out::println);
        
        // ============ COMMON DSA PATTERNS ============
        
        // Building result list incrementally
        List<Integer> result = new ArrayList<>();
        for(int i = 0; i < 10; i++) {
            if(i % 2 == 0) {
                result.add(i);  // [0, 2, 4, 6, 8]
            }
        }
        
        // Two pointers on ArrayList
        List<Integer> twoPointerList = Arrays.asList(1, 2, 3, 4, 5);
        int left = 0, right = twoPointerList.size() - 1;
        while(left < right) {
            int sum = twoPointerList.get(left) + twoPointerList.get(right);
            // ... do something with sum
            left++;
            right--;
        }
        
        // Frequency counting with ArrayList
        List<Character> chars = Arrays.asList('a', 'b', 'a', 'c', 'b', 'a');
        Map<Character, Integer> freq = new HashMap<>();
        for(char c : chars) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        
        // ============ PERFORMANCE CONSIDERATIONS ============
        
        // BAD: Frequent insertion at beginning (O(n) each time)
        List<Integer> bad = new ArrayList<>();
        for(int i = 0; i < 1000; i++) {
            bad.add(0, i);  // Shifts all elements!
        }
        
        // GOOD: Add to end, then reverse if needed
        List<Integer> good = new ArrayList<>();
        for(int i = 0; i < 1000; i++) {
            good.add(i);  // O(1) amortized
        }
        Collections.reverse(good);  // O(n) once
        
        // Pre-sizing when you know approximate size
        List<Integer> optimized = new ArrayList<>(1000);  // Avoids resizing
        
        // ============ ARRAYLIST VS OTHER COLLECTIONS ============
        
        // ArrayList: Good for random access, bad for frequent insertions/deletions in middle
        // LinkedList: Good for insertions/deletions, bad for random access
        // Vector: Synchronized ArrayList (usually avoid)
        
        // When to use ArrayList:
        // - Need indexed access: list.get(i)
        // - Mostly adding/removing at end
        // - Iterating through all elements
        // - Need to sort the collection
        
        // ============ COMMON MISTAKES TO AVOID ============
        
        // MISTAKE 1: Using == instead of .equals()
        List<String> list_a = Arrays.asList("hello");
        List<String> list_b = Arrays.asList("hello");
        System.out.println(list_a.equals(list_b));  // true - correct
        System.out.println(list_a == list_b);       // false - wrong!
        
        // MISTAKE 2: Modifying list while iterating
        List<Integer> toModify = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        // BAD:
        // for(Integer num : toModify) {
        //     if(num % 2 == 0) toModify.remove(num); // ConcurrentModificationException!
        // }
        
        // GOOD: Use iterator or iterate backwards
        toModify.removeIf(num -> num % 2 == 0);  // Java 8+ way
        
        // Or backwards iteration:
        for(int i = toModify.size() - 1; i >= 0; i--) {
            if(toModify.get(i) % 2 == 0) {
                toModify.remove(i);
            }
        }
    }
}