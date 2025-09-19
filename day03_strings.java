import java.util.*;

public class StringOperations {
    public static void main(String[] args) {
        // ============ STRING CREATION & BASIC INFO ============
        
        String str1 = "Hello World";
        String str2 = new String("Hello World");  // Less common, avoid unless needed
        String str3 = "";  // Empty string
        
        // LENGTH (method, not property!)
        System.out.println("Length: " + str1.length());  // 11
        
        // CHECK IF EMPTY
        System.out.println("Is empty: " + str1.isEmpty());     // false
        System.out.println("Is blank: " + str1.isBlank());     // false (Java 11+)
        
        // ============ STRING ACCESS & INDEXING ============
        
        String text = "Programming";
        
        // GET CHARACTER AT INDEX (like arr[i] but method call)
        char firstChar = text.charAt(0);        // 'P'
        char lastChar = text.charAt(text.length() - 1);  // 'g'
        
        // SUBSTRING (like Python slicing but different syntax)
        String sub1 = text.substring(3);        // "gramming" - from index 3 to end
        String sub2 = text.substring(3, 7);     // "gram" - from index 3 to 6 (end exclusive)
        
        // FIND INDEX OF CHARACTER/SUBSTRING
        int index1 = text.indexOf('r');         // 1 (first occurrence)
        int index2 = text.indexOf("gram");      // 3
        int index3 = text.lastIndexOf('m');     // 9 (last occurrence)
        int notFound = text.indexOf('z');       // -1 (not found)
        
        // ============ STRING COMPARISON ============
        
        String a = "hello";
        String b = "hello";
        String c = "HELLO";
        
        // EQUALITY (NEVER use == for strings!)
        System.out.println(a.equals(b));           // true
        System.out.println(a == b);                // might be true (but don't rely on it!)
        System.out.println(a.equals(c));           // false
        System.out.println(a.equalsIgnoreCase(c)); // true
        
        // COMPARISON (lexicographic)
        System.out.println(a.compareTo(b));        // 0 (equal)
        System.out.println(a.compareTo("apple"));  // positive (comes after)
        System.out.println(a.compareToIgnoreCase(c)); // 0 (equal ignoring case)
        
        // ============ STRING CHECKING METHODS ============
        
        String sample = "Java Programming 123";
        
        // STARTS/ENDS WITH
        System.out.println(sample.startsWith("Java"));    // true
        System.out.println(sample.endsWith("123"));       // true
        
        // CONTAINS
        System.out.println(sample.contains("Program"));   // true
        
        // CHARACTER TYPE CHECKS (entire string)
        String nums = "12345";
        String letters = "abcDE";
        System.out.println(nums.matches("\\d+"));         // true (all digits)
        System.out.println(letters.matches("[a-zA-Z]+"));  // true (all letters)
        
        // ============ STRING MODIFICATION (returns new string!) ============
        
        String original = "  Hello World  ";
        
        // CASE CONVERSION
        System.out.println(original.toLowerCase());    // "  hello world  "
        System.out.println(original.toUpperCase());    // "  HELLO WORLD  "
        
        // WHITESPACE REMOVAL
        System.out.println(original.trim());           // "Hello World"
        System.out.println(original.strip());          // "Hello World" (Java 11+, better Unicode)
        
        // REPLACEMENT
        String replaced1 = original.replace(" ", "_");      // "__Hello_World__"
        String replaced2 = original.replace("Hello", "Hi"); // "  Hi World  "
        String replaced3 = original.replaceAll("\\s+", "_"); // "_Hello_World_" (regex)
        String replaced4 = original.replaceFirst("l", "L");  // "  HeLlo World  "
        
        // ============ STRING SPLITTING & JOINING ============
        
        String sentence = "apple,banana,cherry,date";
        
        // SPLIT (returns String array)
        String[] fruits = sentence.split(",");        // ["apple", "banana", "cherry", "date"]
        String[] words = "hello world java".split(" "); // ["hello", "world", "java"]
        
        // Split with limit
        String[] limited = sentence.split(",", 2);    // ["apple", "banana,cherry,date"]
        
        // JOIN (static method)
        String joined1 = String.join("-", fruits);    // "apple-banana-cherry-date"
        String joined2 = String.join(" | ", "a", "b", "c"); // "a | b | c"
        
        // ============ STRING CONVERSION ============
        
        // TO STRING (various types)
        int num = 42;
        double pi = 3.14159;
        boolean flag = true;
        
        String str_num = String.valueOf(num);         // "42"
        String str_pi = String.valueOf(pi);           // "3.14159"
        String str_flag = String.valueOf(flag);       // "true"
        
        // Alternative conversion
        String str_num2 = Integer.toString(num);      // "42"
        String str_num3 = "" + num;                   // "42" (quick but not recommended)
        
        // FROM STRING TO NUMBERS
        String numStr = "123";
        String doubleStr = "45.67";
        
        int parsed_int = Integer.parseInt(numStr);       // 123
        double parsed_double = Double.parseDouble(doubleStr); // 45.67
        
        // Safe parsing (handles exceptions)
        try {
            int safe_parse = Integer.parseInt("abc");  // NumberFormatException
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format");
        }
        
        // ============ STRING FORMATTING ============
        
        String name = "Alice";
        int age = 25;
        double score = 95.5;
        
        // Using String.format (like printf)
        String formatted1 = String.format("Name: %s, Age: %d, Score: %.2f", name, age, score);
        
        // Using printf directly
        System.out.printf("Hello %s, you scored %.1f%%\n", name, score);
        
        // ============ STRINGBUILDER (for multiple modifications) ============
        
        // INEFFICIENT (creates new string each time)
        String inefficient = "";
        for(int i = 0; i < 1000; i++) {
            inefficient += i + " ";  // DON'T do this for large loops!
        }
        
        // EFFICIENT (modifies same object)
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < 10; i++) {
            sb.append(i).append(" ");
        }
        String efficient = sb.toString();  // "0 1 2 3 4 5 6 7 8 9 "
        
        // StringBuilder common methods
        StringBuilder builder = new StringBuilder("Hello");
        builder.append(" World");           // "Hello World"
        builder.insert(5, " Beautiful");   // "Hello Beautiful World"
        builder.delete(5, 15);             // "Hello World"
        builder.reverse();                 // "dlroW olleH"
        builder.setLength(5);              // "dlroW" (truncate)
        
        // ============ COMMON DSA STRING PATTERNS ============
        
        // Check if palindrome
        String word = "racecar";
        boolean isPalindrome = word.equals(new StringBuilder(word).reverse().toString());
        
        // Count character frequency
        String input = "programming";
        Map<Character, Integer> freq = new HashMap<>();
        for(char c : input.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        
        // Convert string to char array (for manipulation)
        char[] chars = input.toCharArray();
        
        // Convert char array back to string
        String fromChars = new String(chars);
        // OR
        String fromChars2 = String.valueOf(chars);
        
        // ============ STRING CONSTANTS & SPECIAL CASES ============
        
        // Empty vs null
        String empty = "";
        String nullStr = null;
        
        // Safe null checking
        if(nullStr != null && !nullStr.isEmpty()) {
            System.out.println("String is valid");
        }
        
        // Or use utility (if available)
        // Objects.isNull(str) or str == null
        
        // Common escape sequences
        String escaped = "He said \"Hello\"\nNext line\tTabbed";
        System.out.println(escaped);
        
        // Raw strings (Java 15+ text blocks)
        String multiline = """
                This is a
                multiline string
                with proper formatting
                """;
    }
}