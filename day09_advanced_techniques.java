import java.util.*;
import java.util.stream.*;
import java.util.function.*;

public class AdvancedTechniquesIntegration {
    public static void main(String[] args) {
        
        // ============ ADVANCED COLLECTION COMBINATIONS ============
        
        // Technique 1: Multiple data structures for O(1) operations
        // Example: LRU Cache implementation concept
        Map<Integer, String> cache = new LinkedHashMap<Integer, String>() {
            @Override
            protected boolean removeEldestEntry(Map.Entry<Integer, String> eldest) {
                return size() > 3;  // Keep only 3 elements (LRU behavior)
            }
        };
        
        cache.put(1, "one");
        cache.put(2, "two");
        cache.put(3, "three");
        cache.put(4, "four");  // This will remove "one" (eldest)
        System.out.println(cache);  // {2=two, 3=three, 4=four}
        
        // Technique 2: Set + Map combination for bidirectional lookup
        // Example: Word frequency with unique word tracking
        Map<String, Integer> wordCount = new HashMap<>();
        Set<String> uniqueWords = new HashSet<>();
        String[] text = {"apple", "banana", "apple", "cherry", "banana"};
        
        for(String word : text) {
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
            uniqueWords.add(word);
        }
        
        // Now you have both: frequency map AND unique word set
        System.out.println("Unique words: " + uniqueWords.size());    // 3
        System.out.println("Most frequent: " + Collections.max(wordCount.values())); // 2
        
        // Technique 3: TreeMap + HashMap for range queries + fast lookup
        TreeMap<Integer, String> sortedData = new TreeMap<>();
        HashMap<String, Integer> nameToScore = new HashMap<>();
        
        // Build both structures simultaneously
        Map<String, Integer> students = Map.of("Alice", 85, "Bob", 92, "Charlie", 78);
        for(Map.Entry<String, Integer> entry : students.entrySet()) {
            sortedData.put(entry.getValue(), entry.getKey());  // Score -> Name
            nameToScore.put(entry.getKey(), entry.getValue()); // Name -> Score
        }
        
        // Fast operations: O(1) name lookup, O(log n) range queries
        System.out.println("Alice's score: " + nameToScore.get("Alice"));      // O(1)
        System.out.println("Top student: " + sortedData.lastEntry());          // O(log n)
        System.out.println("Students 80+: " + sortedData.tailMap(80));         // O(log n)
        
        // ============ ADVANCED STREAM PATTERNS ============
        
        // Technique 4: Complex grouping with multiple levels
        List<Employee> employees = Arrays.asList(
            new Employee("Alice", "Engineering", 75000, 25),
            new Employee("Bob", "Engineering", 85000, 30),
            new Employee("Charlie", "Marketing", 65000, 28),
            new Employee("David", "Marketing", 70000, 32),
            new Employee("Eve", "Engineering", 95000, 35)
        );
        
        // Group by department, then partition by salary > 75000
        Map<String, Map<Boolean, List<Employee>>> complexGrouping = employees.stream()
            .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.partitioningBy(e -> e.getSalary() > 75000)
            ));
        
        System.out.println("Engineering high earners: " + 
            complexGrouping.get("Engineering").get(true).size()); // 2
        
        // Technique 5: Custom collectors for advanced aggregations
        // Find employee with highest salary in each department
        Map<String, Employee> topByDept = employees.stream()
            .collect(Collectors.toMap(
                Employee::getDepartment,
                Function.identity(),
                BinaryOperator.maxBy(Comparator.comparing(Employee::getSalary))
            ));
        
        // Technique 6: Parallel processing with streams (use carefully!)
        List<Integer> largeDataset = IntStream.rangeClosed(1, 1_000_000)
                                            .boxed()
                                            .collect(Collectors.toList());
        
        // Compute sum of squares (CPU-intensive operation)
        long sumOfSquares = largeDataset.parallelStream()
                                       .mapToLong(n -> (long) n * n)
                                       .sum();
        
        // ============ ADVANCED ALGORITHM PATTERNS ============
        
        // Technique 7: Two pointers with multiple data structures
        // Example: Three Sum problem approach
        int[] nums = {-1, 0, 1, 2, -1, -4};
        Arrays.sort(nums);  // Essential for two pointers
        
        Set<List<Integer>> threeSumResults = new HashSet<>();
        for(int i = 0; i < nums.length - 2; i++) {
            if(i > 0 && nums[i] == nums[i-1]) continue;  // Skip duplicates
            
            int left = i + 1, right = nums.length - 1;
            while(left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if(sum == 0) {
                    threeSumResults.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    while(left < right && nums[left] == nums[left+1]) left++;
                    while(left < right && nums[right] == nums[right-1]) right--;
                    left++;
                    right--;
                } else if(sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        
        // Technique 8: Sliding window with HashMap for character problems
        // Example: Longest substring without repeating characters
        String s = "abcabcbb";
        Map<Character, Integer> charLastIndex = new HashMap<>();
        int maxLength = 0;
        int windowStart = 0;
        
        for(int windowEnd = 0; windowEnd < s.length(); windowEnd++) {
            char currentChar = s.charAt(windowEnd);
            
            if(charLastIndex.containsKey(currentChar)) {
                windowStart = Math.max(windowStart, charLastIndex.get(currentChar) + 1);
            }
            
            charLastIndex.put(currentChar, windowEnd);
            maxLength = Math.max(maxLength, windowEnd - windowStart + 1);
        }
        System.out.println("Longest unique substring length: " + maxLength); // 3
        
        // Technique 9: Union-Find (Disjoint Set) pattern
        UnionFind uf = new UnionFind(10);
        uf.union(1, 2);
        uf.union(3, 4);
        uf.union(2, 3);
        System.out.println("Are 1 and 4 connected? " + uf.isConnected(1, 4)); // true
        
        // Technique 10: Trie (Prefix Tree) for string problems
        Trie trie = new Trie();
        String[] words = {"apple", "app", "application", "apply"};
        for(String word : words) {
            trie.insert(word);
        }
        
        System.out.println("Words starting with 'app': " + trie.wordsWithPrefix("app"));
        
        // ============ ADVANCED INPUT/OUTPUT PATTERNS ============
        
        // Technique 11: Fast input parsing for competitive programming
        Scanner sc = new Scanner(System.in);
        
        // Reading matrix efficiently
        System.out.println("Enter matrix dimensions (rows cols):");
        // int rows = sc.nextInt();
        // int cols = sc.nextInt();
        // int[][] matrix = new int[rows][cols];
        // for(int i = 0; i < rows; i++) {
        //     for(int j = 0; j < cols; j++) {
        //         matrix[i][j] = sc.nextInt();
        //     }
        // }
        
        // Reading variable-length input
        System.out.println("Enter numbers (end with -1):");
        List<Integer> variableInput = new ArrayList<>();
        // int num;
        // while((num = sc.nextInt()) != -1) {
        //     variableInput.add(num);
        // }
        
        // ============ COMPLEX PROBLEM-SOLVING PATTERNS ============
        
        // Technique 12: State machine using enum and map
        StateMachine machine = new StateMachine();
        machine.process("START");
        machine.process("WORK");
        machine.process("COMPLETE");
        
        // Technique 13: Memoization pattern for dynamic programming
        Map<Integer, Integer> fibMemo = new HashMap<>();
        System.out.println("Fibonacci(10): " + fibonacciMemoized(10, fibMemo));
        
        // Technique 14: Builder pattern for complex object construction
        QueryBuilder query = new QueryBuilder()
            .select("name", "age")
            .from("users")
            .where("age > 18")
            .orderBy("name")
            .limit(10);
        System.out.println(query.build());
        
        // ============ PERFORMANCE OPTIMIZATION TECHNIQUES ============
        
        // Technique 15: Choose right data structure for use case
        // Use case: Frequent insertions at beginning
        LinkedList<Integer> linkedList = new LinkedList<>();  // O(1) insertion at head
        ArrayList<Integer> arrayList = new ArrayList<>();     // O(n) insertion at head
        
        // Use case: Random access needed
        // ArrayList is better than LinkedList for random access
        
        // Use case: Unique elements with fast lookup
        HashSet<String> uniqueItems = new HashSet<>();  // O(1) average
        TreeSet<String> sortedUnique = new TreeSet<>(); // O(log n) but sorted
        
        // Technique 16: Lazy evaluation patterns
        // Create expensive computation only when needed
        Supplier<List<Integer>> expensiveComputation = () -> {
            System.out.println("Computing expensive result...");
            return IntStream.rangeClosed(1, 1000000)
                          .boxed()
                          .collect(Collectors.toList());
        };
        
        // Only computed when get() is called
        // List<Integer> result = expensiveComputation.get();
        
        // ============ ERROR HANDLING PATTERNS ============
        
        // Technique 17: Safe parsing with Optional
        String[] numberStrings = {"123", "456", "abc", "789"};
        List<Integer> parsedNumbers = Arrays.stream(numberStrings)
            .map(s -> {
                try {
                    return Optional.of(Integer.parseInt(s));
                } catch (NumberFormatException e) {
                    return Optional.<Integer>empty();
                }
            })
            .filter(Optional::isPresent)
            .map(Optional::get)
            .collect(Collectors.toList());
        System.out.println("Successfully parsed: " + parsedNumbers);
        
        // ============ INTERVIEW-SPECIFIC PATTERNS ============
        
        // Technique 18: Template for common interview problems
        
        // Two Sum template
        Map<Integer, Integer> twoSumMap = new HashMap<>();
        int[] twoSumArray = {2, 7, 11, 15};
        int target = 9;
        
        for(int i = 0; i < twoSumArray.length; i++) {
            int complement = target - twoSumArray[i];
            if(twoSumMap.containsKey(complement)) {
                System.out.println("Two sum indices: " + twoSumMap.get(complement) + ", " + i);
                break;
            }
            twoSumMap.put(twoSumArray[i], i);
        }
        
        // Valid Parentheses template
        String parentheses = "({[]})";
        Stack<Character> stack = new Stack<>();
        Map<Character, Character> pairs = Map.of(')', '(', '}', '{', ']', '[');
        boolean isValid = true;
        
        for(char c : parentheses.toCharArray()) {
            if(pairs.containsValue(c)) {  // Opening bracket
                stack.push(c);
            } else if(pairs.containsKey(c)) {  // Closing bracket
                if(stack.isEmpty() || stack.pop() != pairs.get(c)) {
                    isValid = false;
                    break;
                }
            }
        }
        isValid = isValid && stack.isEmpty();
        System.out.println("Valid parentheses: " + isValid);
        
        // Technique 19: Debug patterns for interviews
        // Add debug prints that can be easily removed
        boolean DEBUG = false;
        if(DEBUG) {
            System.out.println("Debug: Current state = " + stack);
        }
        
        // Quick array/list inspection
        int[] debugArray = {1, 2, 3, 4, 5};
        System.out.println("Array state: " + Arrays.toString(debugArray));
        
        // ============ INTEGRATION EXAMPLES ============
        
        // Example 1: Combine multiple techniques for complex problem
        // Find top 3 most frequent words longer than 3 characters
        String document = "the quick brown fox jumps over the lazy dog the fox is quick";
        
        Map<String, Long> wordFrequency = Arrays.stream(document.split("\\s+"))
            .filter(word -> word.length() > 3)  // Filter short words
            .collect(Collectors.groupingBy(
                Function.identity(),
                Collectors.counting()
            ));
        
        List<String> top3Words = wordFrequency.entrySet().stream()
            .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
            .limit(3)
            .map(Map.Entry::getKey)
            .collect(Collectors.toList());
        
        System.out.println("Top 3 frequent long words: " + top3Words);
        
        // Example 2: Multi-level data processing
        // Group employees by department, find average salary, sort by average
        Map<String, Double> avgSalaryByDept = employees.stream()
            .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.averagingDouble(Employee::getSalary)
            ));
        
        List<Map.Entry<String, Double>> sortedDepts = avgSalaryByDept.entrySet().stream()
            .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
            .collect(Collectors.toList());
        
        System.out.println("Departments by average salary: " + sortedDepts);
        
        sc.close();
    }
    
    // ============ HELPER CLASSES FOR ADVANCED PATTERNS ============
    
    static class Employee {
        private String name, department;
        private double salary;
        private int age;
        
        public Employee(String name, String department, double salary, int age) {
            this.name = name;
            this.department = department;
            this.salary = salary;
            this.age = age;
        }
        
        // Getters
        public String getName() { return name; }
        public String getDepartment() { return department; }
        public double getSalary() { return salary; }
        public int getAge() { return age; }
        
        @Override
        public String toString() {
            return name + "(" + department + ", $" + salary + ")";
        }
    }
    
    static class UnionFind {
        private int[] parent, rank;
        
        public UnionFind(int n) {
            parent = new int[n];
            rank = new int[n];
            for(int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }
        
        public int find(int x) {
            if(parent[x] != x) {
                parent[x] = find(parent[x]);  // Path compression
            }
            return parent[x];
        }
        
        public void union(int x, int y) {
            int px = find(x), py = find(y);
            if(px == py) return;
            
            if(rank[px] < rank[py]) {
                parent[px] = py;
            } else if(rank[px] > rank[py]) {
                parent[py] = px;
            } else {
                parent[py] = px;
                rank[px]++;
            }
        }
        
        public boolean isConnected(int x, int y) {
            return find(x) == find(y);
        }
    }
    
    static class Trie {
        private TrieNode root = new TrieNode();
        
        static class TrieNode {
            Map<Character, TrieNode> children = new HashMap<>();
            boolean isEndOfWord = false;
        }
        
        public void insert(String word) {
            TrieNode current = root;
            for(char c : word.toCharArray()) {
                current.children.putIfAbsent(c, new TrieNode());
                current = current.children.get(c);
            }
            current.isEndOfWord = true;
        }
        
        public List<String> wordsWithPrefix(String prefix) {
            TrieNode current = root;
            for(char c : prefix.toCharArray()) {
                if(!current.children.containsKey(c)) {
                    return Collections.emptyList();
                }
                current = current.children.get(c);
            }
            
            List<String> result = new ArrayList<>();
            dfs(current, prefix, result);
            return result;
        }
        
        private void dfs(TrieNode node, String prefix, List<String> result) {
            if(node.isEndOfWord) {
                result.add(prefix);
            }
            for(Map.Entry<Character, TrieNode> entry : node.children.entrySet()) {
                dfs(entry.getValue(), prefix + entry.getKey(), result);
            }
        }
    }
    
    enum State { START, WORKING, COMPLETED, ERROR }
    
    static class StateMachine {
        private State current = State.START;
        private Map<State, Map<String, State>> transitions;
        
        public StateMachine() {
            transitions = Map.of(
                State.START, Map.of("WORK", State.WORKING),
                State.WORKING, Map.of("COMPLETE", State.COMPLETED, "ERROR", State.ERROR),
                State.COMPLETED, Map.of("RESTART", State.START),
                State.ERROR, Map.of("RETRY", State.WORKING, "RESTART", State.START)
            );
        }
        
        public void process(String event) {
            Map<String, State> currentTransitions = transitions.get(current);
            if(currentTransitions != null && currentTransitions.containsKey(event)) {
                State next = currentTransitions.get(event);
                System.out.println(current + " --[" + event + "]--> " + next);
                current = next;
            } else {
                System.out.println("Invalid transition: " + event + " from " + current);
            }
        }
    }
    
    static class QueryBuilder {
        private StringBuilder query = new StringBuilder();
        
        public QueryBuilder select(String... columns) {
            query.append("SELECT ").append(String.join(", ", columns));
            return this;
        }
        
        public QueryBuilder from(String table) {
            query.append(" FROM ").append(table);
            return this;
        }
        
        public QueryBuilder where(String condition) {
            query.append(" WHERE ").append(condition);
            return this;
        }
        
        public QueryBuilder orderBy(String column) {
            query.append(" ORDER BY ").append(column);
            return this;
        }
        
        public QueryBuilder limit(int count) {
            query.append(" LIMIT ").append(count);
            return this;
        }
        
        public String build() {
            return query.toString();
        }
    }
    
    private static int fibonacciMemoized(int n, Map<Integer, Integer> memo) {
        if(n <= 1) return n;
        if(memo.containsKey(n)) return memo.get(n);
        
        int result = fibonacciMemoized(n-1, memo) + fibonacciMemoized(n-2, memo);
        memo.put(n, result);
        return result;
    }
}