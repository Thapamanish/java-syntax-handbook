import java.util.*;
import java.util.stream.Collectors;

public class CommonUtilityMethods {
    public static void main(String[] args) {
        
        // ============ MATH CLASS UTILITIES ============
        
        // BASIC MATH OPERATIONS
        System.out.println("Absolute value: " + Math.abs(-42));        // 42
        System.out.println("Max of two: " + Math.max(10, 20));         // 20
        System.out.println("Min of two: " + Math.min(10, 20));         // 10
        
        // POWER AND ROOTS
        System.out.println("Power: " + Math.pow(2, 3));                // 8.0
        System.out.println("Square root: " + Math.sqrt(16));           // 4.0
        System.out.println("Cube root: " + Math.cbrt(27));             // 3.0
        
        // ROUNDING OPERATIONS
        double pi = 3.14159;
        System.out.println("Ceiling: " + Math.ceil(pi));               // 4.0
        System.out.println("Floor: " + Math.floor(pi));                // 3.0
        System.out.println("Round: " + Math.round(pi));                // 3
        
        // For more precision control, use DecimalFormat or BigDecimal
        System.out.printf("Formatted: %.2f%n", pi);                    // 3.14
        
        // LOGARITHMS
        System.out.println("Natural log: " + Math.log(Math.E));        // 1.0
        System.out.println("Base 10 log: " + Math.log10(100));         // 2.0
        System.out.println("Log base 2: " + (Math.log(8) / Math.log(2))); // 3.0
        
        // TRIGONOMETRY (rarely used in DSA, but good to know)
        System.out.println("Sin(π/2): " + Math.sin(Math.PI / 2));      // 1.0
        System.out.println("Cos(0): " + Math.cos(0));                  // 1.0
        
        // RANDOM NUMBERS
        System.out.println("Random double [0,1): " + Math.random());
        System.out.println("Random int [0,10): " + (int)(Math.random() * 10));
        
        // Better random with Random class
        Random rand = new Random();
        System.out.println("Random int: " + rand.nextInt());           // Any int
        System.out.println("Random int [0,100): " + rand.nextInt(100)); // 0-99
        System.out.println("Random boolean: " + rand.nextBoolean());
        
        // USEFUL DSA CONSTANTS
        System.out.println("Pi: " + Math.PI);                          // 3.141592653589793
        System.out.println("E: " + Math.E);                            // 2.718281828459045
        
        // ============ COLLECTIONS CLASS UTILITIES ============
        
        List<Integer> numbers = new ArrayList<>(Arrays.asList(5, 2, 8, 1, 9));
        
        // SORTING
        Collections.sort(numbers);                                      // [1, 2, 5, 8, 9]
        Collections.sort(numbers, Collections.reverseOrder());          // [9, 8, 5, 2, 1]
        
        List<String> words = new ArrayList<>(Arrays.asList("banana", "apple", "cherry"));
        Collections.sort(words);                                        // [apple, banana, cherry]
        Collections.sort(words, (a, b) -> a.length() - b.length());    // Sort by length
        
        // SEARCHING (binary search - list must be sorted!)
        Collections.sort(numbers);  // Make sure it's sorted first
        int index = Collections.binarySearch(numbers, 5);               // Returns index of 5
        int notFound = Collections.binarySearch(numbers, 3);            // Returns negative value
        
        // MANIPULATION
        Collections.reverse(numbers);                                   // Reverse the list
        Collections.shuffle(numbers);                                   // Random shuffle
        Collections.rotate(numbers, 2);                                 // Rotate right by 2 positions
        Collections.swap(numbers, 0, numbers.size() - 1);              // Swap first and last
        
        // FINDING MIN/MAX
        Integer min = Collections.min(numbers);
        Integer max = Collections.max(numbers);
        String shortest = Collections.min(words, (a, b) -> a.length() - b.length());
        
        // FREQUENCY COUNTING
        List<String> items = Arrays.asList("apple", "banana", "apple", "cherry", "apple");
        int appleCount = Collections.frequency(items, "apple");         // 3
        
        // FILL AND REPLACE
        List<String> list = new ArrayList<>(Arrays.asList("a", "b", "c", "d"));
        Collections.fill(list, "x");                                    // [x, x, x, x]
        
        List<String> list2 = new ArrayList<>(Arrays.asList("a", "b", "a", "c"));
        Collections.replaceAll(list2, "a", "z");                       // [z, b, z, c]
        
        // CREATE SPECIAL COLLECTIONS
        List<String> emptyList = Collections.emptyList();              // Immutable empty list
        Set<String> emptySet = Collections.emptySet();                 // Immutable empty set
        Map<String, Integer> emptyMap = Collections.emptyMap();        // Immutable empty map
        
        List<String> singletonList = Collections.singletonList("item"); // Immutable single-item list
        Set<String> singletonSet = Collections.singleton("item");      // Immutable single-item set
        
        // REPEATED ELEMENTS
        List<String> repeated = Collections.nCopies(5, "hello");       // [hello, hello, hello, hello, hello]
        
        // MAKE COLLECTIONS UNMODIFIABLE
        List<Integer> mutableList = new ArrayList<>(Arrays.asList(1, 2, 3));
        List<Integer> immutableView = Collections.unmodifiableList(mutableList);
        // immutableView.add(4); // Would throw UnsupportedOperationException
        
        // SYNCHRONIZED COLLECTIONS (thread-safe wrappers)
        List<Integer> syncList = Collections.synchronizedList(new ArrayList<>());
        Set<String> syncSet = Collections.synchronizedSet(new HashSet<>());
        Map<String, Integer> syncMap = Collections.synchronizedMap(new HashMap<>());
        
        // ============ OBJECTS CLASS UTILITIES (Java 7+) ============
        
        String str1 = "hello";
        String str2 = null;
        String str3 = "hello";
        
        // NULL-SAFE EQUALITY
        System.out.println(Objects.equals(str1, str3));                // true
        System.out.println(Objects.equals(str1, str2));                // false
        System.out.println(Objects.equals(str2, null));                // true
        // Compare with: str1.equals(str2) would throw NullPointerException!
        
        // NULL-SAFE HASH CODE
        System.out.println(Objects.hashCode(str1));                    // Same as str1.hashCode()
        System.out.println(Objects.hashCode(str2));                    // 0 (safe for null)
        
        // HASH CODE FOR MULTIPLE OBJECTS
        System.out.println(Objects.hash(str1, str3, 42));              // Combined hash
        
        // NULL CHECKS
        String nonNull = Objects.requireNonNull(str1);                 // Returns str1 or throws
        // String wouldThrow = Objects.requireNonNull(str2);           // Throws NullPointerException
        String withMessage = Objects.requireNonNull(str1, "String cannot be null");
        
        // NULL CHECKS (boolean returns)
        System.out.println(Objects.isNull(str2));                      // true
        System.out.println(Objects.nonNull(str1));                     // true
        
        // TO STRING (null-safe)
        System.out.println(Objects.toString(str1));                    // "hello"
        System.out.println(Objects.toString(str2));                    // "null"
        System.out.println(Objects.toString(str2, "default"));         // "default"
        
        // DEEP EQUALITY (for arrays)
        int[] arr1 = {1, 2, 3};
        int[] arr2 = {1, 2, 3};
        System.out.println(Objects.deepEquals(arr1, arr2));            // true
        
        // ============ ARRAYS CLASS UTILITIES ============
        
        int[] array1 = {5, 2, 8, 1, 9};
        
        // SORTING
        Arrays.sort(array1);                                           // [1, 2, 5, 8, 9]
        
        // SEARCHING (binary search - array must be sorted!)
        int pos = Arrays.binarySearch(array1, 5);                     // Returns index
        
        // COPYING
        int[] copy1 = Arrays.copyOf(array1, array1.length);           // Full copy
        int[] copy2 = Arrays.copyOf(array1, 10);                      // Copy with new size (pads with 0)
        int[] subCopy = Arrays.copyOfRange(array1, 1, 4);             // Copy range [1, 4)
        
        // EQUALITY
        int[] array2 = {1, 2, 5, 8, 9};
        System.out.println(Arrays.equals(array1, array2));            // true
        
        // FILL
        int[] toFill = new int[5];
        Arrays.fill(toFill, 42);                                       // [42, 42, 42, 42, 42]
        Arrays.fill(toFill, 1, 3, 99);                                // [42, 99, 99, 42, 42]
        
        // TO STRING
        System.out.println(Arrays.toString(array1));                  // [1, 2, 5, 8, 9]
        
        // 2D ARRAY UTILITIES
        int[][] matrix = {{1, 2}, {3, 4}};
        System.out.println(Arrays.deepToString(matrix));              // [[1, 2], [3, 4]]
        
        int[][] matrix2 = {{1, 2}, {3, 4}};
        System.out.println(Arrays.deepEquals(matrix, matrix2));       // true
        
        // STREAM FROM ARRAY
        int sum = Arrays.stream(array1).sum();                        // 25
        List<Integer> listFromArray = Arrays.stream(array1)
                                           .boxed()
                                           .collect(Collectors.toList());
        
        // ============ STRING UTILITIES (commonly used) ============
        
        String text = "  Hello World  ";
        
        // BASIC STRING CHECKS
        System.out.println(text.isEmpty());                           // false
        System.out.println(text.isBlank());                           // false (Java 11+)
        System.out.println("   ".isBlank());                          // true (Java 11+)
        
        // WHITESPACE HANDLING
        System.out.println("'" + text.trim() + "'");                  // 'Hello World'
        System.out.println("'" + text.strip() + "'");                 // 'Hello World' (Java 11+, Unicode-aware)
        
        // REPEATING STRINGS (Java 11+)
        System.out.println("ha".repeat(3));                           // "hahaha"
        
        // LINES (Java 11+)
        String multiline = "line1\nline2\nline3";
        multiline.lines().forEach(System.out::println);
        
        // ============ COMMON DSA UTILITY PATTERNS ============
        
        // Pattern 1: Generate range of numbers
        List<Integer> range = IntStream.rangeClosed(1, 10)
                                     .boxed()
                                     .collect(Collectors.toList());
        
        // Pattern 2: Initialize 2D array with specific value
        int[][] grid = new int[3][4];
        for(int[] row : grid) {
            Arrays.fill(row, -1);  // Fill each row with -1
        }
        
        // Pattern 3: Find min/max in array
        int[] nums = {5, 2, 8, 1, 9};
        int minVal = Arrays.stream(nums).min().orElse(Integer.MAX_VALUE);
        int maxVal = Arrays.stream(nums).max().orElse(Integer.MIN_VALUE);
        
        // Pattern 4: Check if array is sorted
        boolean isSorted = IntStream.range(0, nums.length - 1)
                                  .allMatch(i -> nums[i] <= nums[i + 1]);
        
        // Pattern 5: Rotate array elements
        List<Integer> toRotate = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        Collections.rotate(toRotate, 2);  // [4, 5, 1, 2, 3] - rotate right by 2
        
        // Pattern 6: Safe string comparison (avoid NullPointerException)
        String input = getUserInput(); // Might return null
        if("expected".equals(input)) {  // Put constant first - won't throw NPE
            System.out.println("Match found");
        }
        
        // Pattern 7: Convert between collections efficiently
        int[] primitiveArray = {1, 2, 3, 4, 5};
        
        // Array to List
        List<Integer> fromArray = Arrays.stream(primitiveArray)
                                        .boxed()
                                        .collect(Collectors.toList());
        
        // List to Array
        Integer[] objectArray = fromArray.toArray(new Integer[0]);
        int[] backToPrimitive = fromArray.stream()
                                        .mapToInt(Integer::intValue)
                                        .toArray();
        
        // Pattern 8: Quick frequency map
        String word = "programming";
        Map<Character, Long> charFreq = word.chars()
                                           .mapToObj(c -> (char) c)
                                           .collect(Collectors.groupingBy(
                                               c -> c,
                                               Collectors.counting()
                                           ));
        
        // Pattern 9: Generate combinations/permutations helper
        List<String> items2 = Arrays.asList("A", "B", "C");
        // For combinations, you'd typically write recursive functions
        // But Collections.shuffle() is useful for generating random arrangements
        List<String> shuffled = new ArrayList<>(items2);
        Collections.shuffle(shuffled);
        
        // Pattern 10: Safe division and modulo
        int dividend = 10;
        int divisor = 3;
        
        if(divisor != 0) {  // Always check before division
            int quotient = Math.floorDiv(dividend, divisor);   // Floor division
            int remainder = Math.floorMod(dividend, divisor);  // Floor modulo (handles negatives better)
            System.out.println(quotient + " remainder " + remainder);
        }
        
        // ============ PERFORMANCE TIPS ============
        
        /*
        WHEN TO USE UTILITY METHODS:
        ✅ Arrays.sort() instead of implementing your own sort
        ✅ Collections.binarySearch() for sorted collections
        ✅ Math.max()/min() for comparing numbers
        ✅ Objects.equals() for null-safe comparisons
        ✅ Arrays.toString() for debugging array contents
        
        PERFORMANCE CONSIDERATIONS:
        - Collections.sort() uses Timsort (very efficient)
        - Arrays.binarySearch() is O(log n) but requires sorted data
        - Math utilities are generally faster than manual implementations
        - Collections.frequency() is O(n) - consider using Map for multiple queries
        
        COMMON MISTAKES TO AVOID:
        - Using binarySearch on unsorted data
        - Not checking for division by zero
        - Using == instead of Objects.equals() for object comparison
        - Forgetting that some Collections methods modify the original collection
        */
    }
    
    // Helper method for example
    private static String getUserInput() {
        // Simulate user input that might be null
        return Math.random() > 0.5 ? "expected" : null;
    }
}