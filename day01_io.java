import java.util.*;
import java.io.*;

public class IOBasics {
    public static void main(String[] args) {
        
        // ============= TAKING INPUT =============
        Scanner sc = new Scanner(System.in);
        
        // Reading different data types
        int n = sc.nextInt();                    // Read integer
        long l = sc.nextLong();                  // Read long
        double d = sc.nextDouble();              // Read double
        String word = sc.next();                 // Read single word (stops at space)
        sc.nextLine();                           // Clear buffer after nextInt/next
        String line = sc.nextLine();             // Read entire line
        char ch = sc.next().charAt(0);           // Read single character
        
        // Reading arrays
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }
        
        // Reading 2D arrays
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int[][] matrix = new int[rows][cols];
        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }
        
        // ============= OUTPUT =============
        System.out.println("With new line");     // Print with newline
        System.out.print("Without new line ");   // Print without newline
        System.out.printf("Formatted: %d %s %.2f%n", 10, "text", 3.14159);
        
        // Printing arrays
        System.out.println(Arrays.toString(arr));                    // [1, 2, 3]
        System.out.println(Arrays.deepToString(matrix));            // For 2D arrays
        
        // ============= FAST I/O (For competitive programming) =============
        // Use BufferedReader for faster input
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        try {
            String str = br.readLine();
            int num = Integer.parseInt(br.readLine());
            
            // Reading space-separated integers in one line
            String[] tokens = br.readLine().split(" ");
            int[] nums = new int[tokens.length];
            for(int i = 0; i < tokens.length; i++) {
                nums[i] = Integer.parseInt(tokens[i]);
            }
        } catch(IOException e) {
            e.printStackTrace();
        }
        
        // ============= TYPE CONVERSIONS =============
        // String to primitive
        int intVal = Integer.parseInt("123");
        double doubleVal = Double.parseDouble("3.14");
        long longVal = Long.parseLong("1234567890");
        
        // Primitive to String
        String s1 = String.valueOf(123);
        String s2 = Integer.toString(123);
        String s3 = "" + 123;  // Quick hack
        
        // Character operations
        char c = '5';
        int digit = c - '0';                     // Convert char digit to int
        int digit2 = Character.getNumericValue(c); // Alternative way
        
        sc.close();
    }
}