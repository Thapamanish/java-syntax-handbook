import java.util.*;

public class ArrayOperations {
    public static void main(String[] args) {
        // ============ ARRAY CREATION & INITIALIZATION ============
        
        // Method 1: Declare then initialize
        int[] arr1 = new int[5];                    // [0,0,0,0,0]
        
        // Method 2: Direct initialization
        int[] arr2 = {1, 2, 3, 4, 5};             // [1,2,3,4,5]
        int[] arr3 = new int[]{1, 2, 3, 4, 5};    // Same as above
        
        // Method 3: Fill with specific value
        int[] arr4 = new int[5];
        Arrays.fill(arr4, 9);                      // [9,9,9,9,9]
        
        // ============ COMMON ARRAY OPERATIONS ============
        
        int[] original = {5, 2, 8, 1, 9, 3};
        
        // LENGTH (not .length() - common mistake!)
        System.out.println("Length: " + original.length);  // 6
        
        // COPYING ARRAYS
        int[] copy1 = original.clone();                     // Shallow copy
        int[] copy2 = Arrays.copyOf(original, original.length);
        int[] copy3 = Arrays.copyOfRange(original, 1, 4);  // [2,8,1] - from index 1 to 3
        
        // SORTING
        int[] toSort = original.clone();
        Arrays.sort(toSort);                               // [1,2,3,5,8,9] - modifies original
        System.out.println("Sorted: " + Arrays.toString(toSort));
        
        // Sort in reverse order (descending)
        Integer[] boxed = {5, 2, 8, 1, 9, 3};  // Must use Integer[] for reverse sort
        Arrays.sort(boxed, Collections.reverseOrder());   // [9,8,5,3,2,1]
        
        // SEARCHING
        int[] sorted = {1, 2, 3, 5, 8, 9};
        int index = Arrays.binarySearch(sorted, 5);       // Returns 3 (index of 5)
        int notFound = Arrays.binarySearch(sorted, 4);    // Returns negative value
        
        // Linear search (no built-in method, write manually)
        int target = 8;
        int linearIndex = -1;
        for(int i = 0; i < original.length; i++) {
            if(original[i] == target) {
                linearIndex = i;
                break;
            }
        }
        
        // ============ ARRAY COMPARISON & EQUALITY ============
        
        int[] arr_a = {1, 2, 3};
        int[] arr_b = {1, 2, 3};
        
        // WRONG WAY (compares references, not content)
        System.out.println(arr_a == arr_b);              // false
        
        // CORRECT WAY
        System.out.println(Arrays.equals(arr_a, arr_b)); // true
        
        // ============ USEFUL ARRAY UTILITIES ============
        
        // Convert to String for printing
        System.out.println(Arrays.toString(original));   // [5,2,8,1,9,3]
        
        // Fill specific range
        int[] partial = new int[6];
        Arrays.fill(partial, 2, 5, 99);                  // Fill index 2-4 with 99
        
        // Check if array contains element (manual way)
        boolean contains = Arrays.stream(original).anyMatch(x -> x == 8);
        
        // Find min and max (no built-in, use manual or streams)
        int min = Arrays.stream(original).min().getAsInt();  // 1
        int max = Arrays.stream(original).max().getAsInt();  // 9
        
        // ============ 2D ARRAY OPERATIONS ============
        
        // Creation
        int[][] matrix = new int[3][4];                   // 3 rows, 4 columns
        int[][] matrix2 = {{1,2,3}, {4,5,6}, {7,8,9}};  // Direct initialization
        
        // Jagged array (rows of different lengths)
        int[][] jagged = new int[3][];
        jagged[0] = new int[2];  // First row has 2 elements
        jagged[1] = new int[4];  // Second row has 4 elements
        jagged[2] = new int[3];  // Third row has 3 elements
        
        // Printing 2D array
        for(int[] row : matrix2) {
            System.out.println(Arrays.toString(row));
        }
        // Or using deepToString
        System.out.println(Arrays.deepToString(matrix2));
        
        // ============ CONVERTING ARRAYS ============
        
        // int[] to Integer[] (for Collections compatibility)
        int[] primitives = {1, 2, 3, 4, 5};
        Integer[] boxed_arr = Arrays.stream(primitives).boxed().toArray(Integer[]::new);
        
        // Integer[] to int[]
        Integer[] objects = {1, 2, 3, 4, 5};
        int[] primitives2 = Arrays.stream(objects).mapToInt(Integer::intValue).toArray();
        
        // Array to List
        List<Integer> list = Arrays.asList(boxed_arr);
        
        // List to Array
        Integer[] fromList = list.toArray(new Integer[0]);
        
        // ============ COMMON PATTERNS YOU'LL USE ============
        
        // Initialize array with sequence (0,1,2,3,...)
        int[] sequence = new int[5];
        for(int i = 0; i < sequence.length; i++) {
            sequence[i] = i;
        }
        
        // Initialize with custom logic
        int[] squares = new int[5];
        for(int i = 0; i < squares.length; i++) {
            squares[i] = i * i;  // [0,1,4,9,16]
        }
        
        // Reverse array in-place
        int[] toReverse = {1, 2, 3, 4, 5};
        for(int i = 0; i < toReverse.length / 2; i++) {
            int temp = toReverse[i];
            toReverse[i] = toReverse[toReverse.length - 1 - i];
            toReverse[toReverse.length - 1 - i] = temp;
        }
        
        System.out.println("Reversed: " + Arrays.toString(toReverse)); // [5,4,3,2,1]
    }
}