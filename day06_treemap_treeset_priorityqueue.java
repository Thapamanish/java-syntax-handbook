import java.util.*;

public class TreeMapTreeSetPriorityQueueOperations {
    public static void main(String[] args) {
        
        // ============ TREEMAP CREATION & INITIALIZATION ============
        
        // Method 1: Empty TreeMap (natural ordering)
        TreeMap<Integer, String> map1 = new TreeMap<>();
        Map<Integer, String> map2 = new TreeMap<>();  // Preferred (interface)
        
        // Method 2: With custom comparator
        TreeMap<String, Integer> map3 = new TreeMap<>(Collections.reverseOrder()); // Reverse alphabetical
        TreeMap<String, Integer> map4 = new TreeMap<>((a, b) -> a.length() - b.length()); // By length
        
        // Method 3: From existing map
        Map<Integer, String> original = Map.of(3, "three", 1, "one", 2, "two");
        TreeMap<Integer, String> sorted = new TreeMap<>(original);  // Auto-sorts by key
        
        // ============ TREEMAP BASIC OPERATIONS ============
        
        TreeMap<Integer, String> scores = new TreeMap<>();
        
        // PUT operations (same as HashMap)
        scores.put(85, "Alice");     // {85=Alice}
        scores.put(92, "Bob");       // {85=Alice, 92=Bob} - automatically sorted!
        scores.put(78, "Charlie");   // {78=Charlie, 85=Alice, 92=Bob}
        scores.put(95, "David");     // {78=Charlie, 85=Alice, 92=Bob, 95=David}
        
        // GET operations (same as HashMap)
        String topScorer = scores.get(95);  // "David"
        String unknown = scores.getOrDefault(100, "Unknown");  // "Unknown"
        
        // SIZE and basic checks (same as HashMap)
        System.out.println("Size: " + scores.size());  // 4
        System.out.println("Contains 85: " + scores.containsKey(85));  // true
        
        // ============ TREEMAP ORDERED OPERATIONS (UNIQUE TO TREEMAP) ============
        
        // FIRST AND LAST entries
        Map.Entry<Integer, String> firstEntry = scores.firstEntry();    // 78=Charlie
        Map.Entry<Integer, String> lastEntry = scores.lastEntry();      // 95=David
        
        Integer firstKey = scores.firstKey();   // 78
        Integer lastKey = scores.lastKey();     // 95
        
        // CEILING AND FLOOR (closest keys)
        Integer ceilingKey = scores.ceilingKey(80);   // 85 (smallest >= 80)
        Integer floorKey = scores.floorKey(90);       // 85 (largest <= 90)
        
        // HIGHER AND LOWER (strict inequalities)
        Integer higherKey = scores.higherKey(85);     // 92 (smallest > 85)
        Integer lowerKey = scores.lowerKey(85);       // 78 (largest < 85)
        
        // SUBMAPS (views of portions)
        SortedMap<Integer, String> highScores = scores.tailMap(90);  // {92=Bob, 95=David} (>= 90)
        SortedMap<Integer, String> lowScores = scores.headMap(85);   // {78=Charlie} (< 85)
        SortedMap<Integer, String> midScores = scores.subMap(80, 94); // {85=Alice, 92=Bob} ([80, 94))
        
        // POLL operations (remove and return)
        Map.Entry<Integer, String> removedFirst = scores.pollFirstEntry();  // Removes 78=Charlie
        Map.Entry<Integer, String> removedLast = scores.pollLastEntry();    // Removes 95=David
        // scores now: {85=Alice, 92=Bob}
        
        // ============ TREESET CREATION & INITIALIZATION ============
        
        // Method 1: Empty TreeSet (natural ordering)
        TreeSet<Integer> set1 = new TreeSet<>();
        Set<Integer> set2 = new TreeSet<>();  // Preferred (interface)
        
        // Method 2: With custom comparator
        TreeSet<String> set3 = new TreeSet<>(Collections.reverseOrder()); // Reverse alphabetical
        TreeSet<String> set4 = new TreeSet<>((a, b) -> a.length() - b.length()); // By length
        
        // Method 3: From existing collection
        List<Integer> numbers = Arrays.asList(5, 2, 8, 2, 1, 8);  // Has duplicates
        TreeSet<Integer> sortedUnique = new TreeSet<>(numbers);    // {1, 2, 5, 8} - sorted, no duplicates
        
        // ============ TREESET BASIC OPERATIONS ============
        
        TreeSet<Integer> grades = new TreeSet<>();
        
        // ADD elements (automatically sorted, no duplicates)
        grades.add(85);    // {85}
        grades.add(92);    // {85, 92}
        grades.add(78);    // {78, 85, 92}
        grades.add(85);    // {78, 85, 92} - no change, 85 already exists
        
        // CONTAINS and size (same as HashSet)
        boolean has85 = grades.contains(85);  // true
        int size = grades.size();             // 3
        
        // ============ TREESET ORDERED OPERATIONS (UNIQUE TO TREESET) ============
        
        // FIRST AND LAST elements
        Integer first = grades.first();       // 78 (smallest)
        Integer last = grades.last();         // 92 (largest)
        
        // CEILING AND FLOOR (closest elements)
        Integer ceiling = grades.ceiling(80); // 85 (smallest >= 80)
        Integer floor = grades.floor(90);     // 85 (largest <= 90)
        
        // HIGHER AND LOWER (strict inequalities)
        Integer higher = grades.higher(85);   // 92 (smallest > 85)
        Integer lower = grades.lower(85);     // 78 (largest < 85)
        
        // SUBSETS (views of portions)
        SortedSet<Integer> highGrades = grades.tailSet(85);     // {85, 92} (>= 85)
        SortedSet<Integer> lowGrades = grades.headSet(85);      // {78} (< 85)
        SortedSet<Integer> midGrades = grades.subSet(79, 91);   // {85} ([79, 91))
        
        // POLL operations (remove and return)
        Integer removedLowest = grades.pollFirst();   // Removes and returns 78
        Integer removedHighest = grades.pollLast();   // Removes and returns 92
        // grades now: {85}
        
        // DESCENDING operations
        NavigableSet<Integer> descending = grades.descendingSet();  // Descending view
        Iterator<Integer> descendingIter = grades.descendingIterator();
        
        // ============ PRIORITYQUEUE CREATION & INITIALIZATION ============
        
        // Method 1: Min heap (default - smallest element first)
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        
        // Method 2: Max heap (largest element first)
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        
        // Method 3: Custom comparator
        PriorityQueue<String> byLength = new PriorityQueue<>((a, b) -> a.length() - b.length());
        
        // Method 4: With initial capacity
        PriorityQueue<Integer> heap = new PriorityQueue<>(20);
        
        // Method 5: From existing collection
        List<Integer> nums = Arrays.asList(5, 2, 8, 1, 9);
        PriorityQueue<Integer> heapFromList = new PriorityQueue<>(nums);  // Heapified automatically
        
        // ============ PRIORITYQUEUE BASIC OPERATIONS ============
        
        PriorityQueue<Integer> pq = new PriorityQueue<>();  // Min heap
        
        // ADD elements (offer is preferred, add works too)
        pq.offer(30);    // [30]
        pq.offer(10);    // [10, 30] - 10 becomes root (smaller)
        pq.offer(20);    // [10, 30, 20] - maintains heap property
        pq.offer(5);     // [5, 10, 20, 30] - 5 becomes new root
        
        // PEEK (look at top element without removing)
        Integer top = pq.peek();  // 5 (smallest element)
        
        // POLL (remove and return top element)
        Integer removed1 = pq.poll();  // 5, heap becomes [10, 30, 20]
        Integer removed2 = pq.poll();  // 10, heap becomes [20, 30]
        
        // SIZE and empty check
        System.out.println("Size: " + pq.size());      // 2
        System.out.println("Is empty: " + pq.isEmpty()); // false
        
        // CONTAINS (O(n) operation - avoid if possible)
        boolean contains20 = pq.contains(20);  // true
        
        // ============ PRIORITYQUEUE ADVANCED PATTERNS ============
        
        // Pattern 1: Top K elements (using min heap)
        int[] array = {3, 1, 4, 1, 5, 9, 2, 6};
        int k = 3;
        PriorityQueue<Integer> topK = new PriorityQueue<>();  // Min heap
        
        for(int num : array) {
            topK.offer(num);
            if(topK.size() > k) {
                topK.poll();  // Remove smallest when size exceeds k
            }
        }
        // topK now contains the 3 largest elements: [5, 6, 9]
        
        // Pattern 2: Merge K sorted arrays/lists
        int[][] sortedArrays = {{1, 4, 7}, {2, 5, 8}, {3, 6, 9}};
        PriorityQueue<int[]> mergeHeap = new PriorityQueue<>((a, b) -> a[0] - b[0]); // Compare by first element
        
        // Add first element of each array with its array index and element index
        for(int i = 0; i < sortedArrays.length; i++) {
            if(sortedArrays[i].length > 0) {
                mergeHeap.offer(new int[]{sortedArrays[i][0], i, 0}); // {value, arrayIndex, elementIndex}
            }
        }
        
        List<Integer> merged = new ArrayList<>();
        while(!mergeHeap.isEmpty()) {
            int[] current = mergeHeap.poll();
            int value = current[0], arrayIdx = current[1], elemIdx = current[2];
            merged.add(value);
            
            // Add next element from same array if exists
            if(elemIdx + 1 < sortedArrays[arrayIdx].length) {
                mergeHeap.offer(new int[]{
                    sortedArrays[arrayIdx][elemIdx + 1], 
                    arrayIdx, 
                    elemIdx + 1
                });
            }
        }
        
        // Pattern 3: Custom objects in PriorityQueue
        PriorityQueue<Task> taskQueue = new PriorityQueue<>((a, b) -> a.priority - b.priority);
        taskQueue.offer(new Task("Low priority task", 3));
        taskQueue.offer(new Task("High priority task", 1));
        taskQueue.offer(new Task("Medium priority task", 2));
        
        while(!taskQueue.isEmpty()) {
            Task task = taskQueue.poll();
            System.out.println("Processing: " + task.name); // Processes in priority order
        }
        
        // ============ PERFORMANCE COMPARISON ============
        
        /*
        TREEMAP vs HASHMAP:
        - TreeMap: O(log n) for put/get, sorted order, no null keys
        - HashMap: O(1) average for put/get, no order guarantee, allows null
        
        TREESET vs HASHSET:
        - TreeSet: O(log n) for add/contains, sorted order, no null
        - HashSet: O(1) average for add/contains, no order, allows null
        
        PRIORITYQUEUE:
        - offer/poll: O(log n)
        - peek: O(1)
        - contains: O(n) - avoid using this!
        */
        
        // ============ COMMON DSA PATTERNS ============
        
        // Pattern 1: Range sum queries with TreeMap
        TreeMap<Integer, Integer> prefixSums = new TreeMap<>();
        int[] data = {1, 3, 5, 7, 9};
        int sum = 0;
        for(int i = 0; i < data.length; i++) {
            sum += data[i];
            prefixSums.put(i, sum);
        }
        // Query sum in range [1, 3]: prefixSums.floorEntry(3) - prefixSums.floorEntry(0)
        
        // Pattern 2: Sliding window maximum with TreeSet
        int[] nums2 = {1, 3, -1, -3, 5, 3, 6, 7};
        int windowSize = 3;
        TreeSet<Integer> window = new TreeSet<>();
        
        for(int i = 0; i < nums2.length; i++) {
            window.add(nums2[i]);
            
            if(window.size() > windowSize) {
                window.remove(nums2[i - windowSize]);
            }
            
            if(window.size() == windowSize) {
                System.out.println("Window max: " + window.last());
            }
        }
        
        // Pattern 3: Meeting rooms with TreeMap (sweep line)
        TreeMap<Integer, Integer> timeline = new TreeMap<>();
        int[][] meetings = {{0, 30}, {5, 10}, {15, 20}};
        
        for(int[] meeting : meetings) {
            timeline.put(meeting[0], timeline.getOrDefault(meeting[0], 0) + 1);    // Start
            timeline.put(meeting[1], timeline.getOrDefault(meeting[1], 0) - 1);    // End
        }
        
        int activeRooms = 0, maxRooms = 0;
        for(int change : timeline.values()) {
            activeRooms += change;
            maxRooms = Math.max(maxRooms, activeRooms);
        }
        System.out.println("Max meeting rooms needed: " + maxRooms);
    }
    
    // Helper class for PriorityQueue example
    static class Task {
        String name;
        int priority;
        
        Task(String name, int priority) {
            this.name = name;
            this.priority = priority;
        }
    }
}