import java.util.*;
import java.util.stream.*;
import java.util.function.*;

public class StreamsAPIOperations {
    public static void main(String[] args) {
        
        // ============ STREAM CREATION ============
        
        // Method 1: From collections
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        Stream<Integer> stream1 = numbers.stream();
        
        // Method 2: From arrays
        int[] array = {1, 2, 3, 4, 5};
        IntStream stream2 = Arrays.stream(array);
        Stream<Integer> stream3 = Arrays.stream(new Integer[]{1, 2, 3, 4, 5});
        
        // Method 3: Static factory methods
        Stream<String> stream4 = Stream.of("a", "b", "c");
        Stream<Integer> stream5 = Stream.of(1, 2, 3);
        
        // Method 4: Generate streams
        Stream<Double> randomStream = Stream.generate(Math::random).limit(5);
        Stream<Integer> sequentialStream = Stream.iterate(0, n -> n + 2).limit(5); // 0,2,4,6,8
        
        // Method 5: Range streams (primitive streams)
        IntStream range1 = IntStream.range(1, 6);        // 1,2,3,4,5 (exclusive end)
        IntStream range2 = IntStream.rangeClosed(1, 5);   // 1,2,3,4,5 (inclusive end)
        
        // Method 6: Empty streams
        Stream<String> emptyStream = Stream.empty();
        
        // ============ INTERMEDIATE OPERATIONS (return new stream) ============
        
        List<String> words = Arrays.asList("apple", "banana", "cherry", "date", "elderberry");
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        // FILTER - keep elements matching condition
        List<String> longWords = words.stream()
                                     .filter(word -> word.length() > 5)
                                     .collect(Collectors.toList());
        // Result: [banana, cherry, elderberry]
        
        List<Integer> evenNums = nums.stream()
                                    .filter(n -> n % 2 == 0)
                                    .collect(Collectors.toList());
        // Result: [2, 4, 6, 8, 10]
        
        // MAP - transform each element
        List<Integer> wordLengths = words.stream()
                                        .map(String::length)  // Method reference
                                        .collect(Collectors.toList());
        // Result: [5, 6, 6, 4, 10]
        
        List<String> upperWords = words.stream()
                                      .map(word -> word.toUpperCase())  // Lambda
                                      .collect(Collectors.toList());
        // Result: [APPLE, BANANA, CHERRY, DATE, ELDERBERRY]
        
        // FLATMAP - flatten nested structures
        List<List<Integer>> nestedLists = Arrays.asList(
            Arrays.asList(1, 2),
            Arrays.asList(3, 4, 5),
            Arrays.asList(6, 7, 8, 9)
        );
        
        List<Integer> flattened = nestedLists.stream()
                                           .flatMap(Collection::stream)
                                           .collect(Collectors.toList());
        // Result: [1, 2, 3, 4, 5, 6, 7, 8, 9]
        
        // Split strings and flatten
        List<String> sentences = Arrays.asList("hello world", "java streams", "are powerful");
        List<String> allWords = sentences.stream()
                                        .flatMap(sentence -> Arrays.stream(sentence.split(" ")))
                                        .collect(Collectors.toList());
        // Result: [hello, world, java, streams, are, powerful]
        
        // DISTINCT - remove duplicates
        List<Integer> withDups = Arrays.asList(1, 2, 2, 3, 3, 3, 4);
        List<Integer> unique = withDups.stream()
                                      .distinct()
                                      .collect(Collectors.toList());
        // Result: [1, 2, 3, 4]
        
        // SORTED - sort elements
        List<String> unsortedWords = Arrays.asList("zebra", "apple", "banana");
        List<String> sortedWords = unsortedWords.stream()
                                               .sorted()  // Natural ordering
                                               .collect(Collectors.toList());
        // Result: [apple, banana, zebra]
        
        // Sort with custom comparator
        List<String> byLength = words.stream()
                                    .sorted((a, b) -> a.length() - b.length())  // By length
                                    .collect(Collectors.toList());
        
        List<String> byLengthReversed = words.stream()
                                           .sorted(Comparator.comparing(String::length).reversed())
                                           .collect(Collectors.toList());
        
        // LIMIT - take first N elements
        List<Integer> firstFive = nums.stream()
                                     .limit(5)
                                     .collect(Collectors.toList());
        // Result: [1, 2, 3, 4, 5]
        
        // SKIP - skip first N elements
        List<Integer> afterFive = nums.stream()
                                     .skip(5)
                                     .collect(Collectors.toList());
        // Result: [6, 7, 8, 9, 10]
        
        // PEEK - perform action on each element (for debugging)
        List<Integer> processed = nums.stream()
                                     .filter(n -> n % 2 == 0)
                                     .peek(n -> System.out.println("Processing: " + n))
                                     .map(n -> n * 2)
                                     .collect(Collectors.toList());
        
        // ============ TERMINAL OPERATIONS (produce final result) ============
        
        // COLLECT - gather results into collection
        List<Integer> toList = nums.stream()
                                  .filter(n -> n > 5)
                                  .collect(Collectors.toList());
        
        Set<Integer> toSet = nums.stream()
                                .collect(Collectors.toSet());
        
        String joinedString = words.stream()
                                  .collect(Collectors.joining(", "));
        // Result: "apple, banana, cherry, date, elderberry"
        
        String joinedWithDelimiter = words.stream()
                                         .collect(Collectors.joining(", ", "[", "]"));
        // Result: "[apple, banana, cherry, date, elderberry]"
        
        // FOREACH - perform action on each element
        words.stream()
             .filter(word -> word.startsWith("a"))
             .forEach(System.out::println);  // Prints: apple
        
        // REDUCE - combine elements into single value
        Optional<Integer> sum1 = nums.stream()
                                    .reduce((a, b) -> a + b);  // Sum all numbers
        
        Integer sum2 = nums.stream()
                          .reduce(0, (a, b) -> a + b);  // Sum with initial value
        
        Optional<Integer> max = nums.stream()
                                   .reduce(Integer::max);  // Find maximum
        
        Optional<String> longestWord = words.stream()
                                           .reduce((a, b) -> a.length() >= b.length() ? a : b);
        
        // COUNT - count elements
        long count = words.stream()
                         .filter(word -> word.length() > 5)
                         .count();  // Result: 3
        
        // ANYMATCH, ALLMATCH, NONEMATCH - boolean checks
        boolean anyLong = words.stream()
                              .anyMatch(word -> word.length() > 8);  // true (elderberry)
        
        boolean allShort = words.stream()
                               .allMatch(word -> word.length() < 20);  // true
        
        boolean noneEmpty = words.stream()
                                 .noneMatch(String::isEmpty);  // true
        
        // FINDFIRST, FINDANY - find elements
        Optional<String> firstLong = words.stream()
                                         .filter(word -> word.length() > 5)
                                         .findFirst();  // Optional[banana]
        
        Optional<Integer> anyEven = nums.stream()
                                       .filter(n -> n % 2 == 0)
                                       .findAny();  // Optional[2] (or any even number)
        
        // MIN, MAX - find min/max with comparator
        Optional<String> shortest = words.stream()
                                        .min(Comparator.comparing(String::length));  // Optional[date]
        
        Optional<Integer> maximum = nums.stream()
                                       .max(Integer::compareTo);  // Optional[10]
        
        // ============ PRIMITIVE STREAMS (IntStream, LongStream, DoubleStream) ============
        
        // Convert to primitive streams (avoid boxing/unboxing)
        IntStream intStream = nums.stream().mapToInt(Integer::intValue);
        
        // Primitive stream operations
        int sum = nums.stream().mapToInt(Integer::intValue).sum();  // 55
        OptionalDouble average = nums.stream().mapToInt(Integer::intValue).average();  // 5.5
        IntSummaryStatistics stats = nums.stream().mapToInt(Integer::intValue).summaryStatistics();
        
        System.out.println("Sum: " + stats.getSum());         // 55
        System.out.println("Average: " + stats.getAverage()); // 5.5
        System.out.println("Min: " + stats.getMin());         // 1
        System.out.println("Max: " + stats.getMax());         // 10
        System.out.println("Count: " + stats.getCount());     // 10
        
        // ============ ADVANCED COLLECTORS ============
        
        List<Person> people = Arrays.asList(
            new Person("Alice", 25, "Engineering"),
            new Person("Bob", 30, "Marketing"),
            new Person("Charlie", 35, "Engineering"),
            new Person("David", 28, "Marketing"),
            new Person("Eve", 32, "Engineering")
        );
        
        // GROUP BY - group elements by key
        Map<String, List<Person>> byDepartment = people.stream()
            .collect(Collectors.groupingBy(Person::getDepartment));
        // Result: {Engineering=[Alice, Charlie, Eve], Marketing=[Bob, David]}
        
        // GROUP BY with downstream collector
        Map<String, Long> countByDept = people.stream()
            .collect(Collectors.groupingBy(Person::getDepartment, Collectors.counting()));
        // Result: {Engineering=3, Marketing=2}
        
        Map<String, Double> avgAgeByDept = people.stream()
            .collect(Collectors.groupingBy(
                Person::getDepartment,
                Collectors.averagingInt(Person::getAge)
            ));
        // Result: {Engineering=30.67, Marketing=29.0}
        
        // PARTITION BY - split into two groups (true/false)
        Map<Boolean, List<Person>> partitioned = people.stream()
            .collect(Collectors.partitioningBy(person -> person.getAge() >= 30));
        // Result: {false=[Alice, David], true=[Bob, Charlie, Eve]}
        
        // TO MAP - convert to map
        Map<String, Integer> nameToAge = people.stream()
            .collect(Collectors.toMap(
                Person::getName,
                Person::getAge
            ));
        // Result: {Alice=25, Bob=30, Charlie=35, David=28, Eve=32}
        
        // Handle duplicate keys
        Map<String, String> deptToName = people.stream()
            .collect(Collectors.toMap(
                Person::getDepartment,
                Person::getName,
                (existing, replacement) -> existing + ", " + replacement
            ));
        // Result: {Engineering=Alice, Charlie, Eve, Marketing=Bob, David}
        
        // ============ COMMON DSA PATTERNS WITH STREAMS ============
        
        // Pattern 1: Find frequency of elements
        List<String> items = Arrays.asList("apple", "banana", "apple", "cherry", "banana", "apple");
        Map<String, Long> frequency = items.stream()
            .collect(Collectors.groupingBy(
                Function.identity(),  // Use element itself as key
                Collectors.counting()
            ));
        // Result: {apple=3, banana=2, cherry=1}
        
        // Pattern 2: Find top N elements
        List<String> topWords = frequency.entrySet().stream()
            .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
            .limit(2)
            .map(Map.Entry::getKey)
            .collect(Collectors.toList());
        // Result: [apple, banana]
        
        // Pattern 3: Transform and filter in one pipeline
        List<Integer> processedNumbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
            .stream()
            .filter(n -> n % 2 == 0)  // Keep even numbers
            .map(n -> n * n)          // Square them
            .filter(n -> n > 10)      // Keep squares > 10
            .sorted()                 // Sort
            .collect(Collectors.toList());
        // Result: [16, 36, 64, 100]
        
        // Pattern 4: Complex object processing
        List<String> seniorEngineers = people.stream()
            .filter(p -> "Engineering".equals(p.getDepartment()))
            .filter(p -> p.getAge() >= 30)
            .map(Person::getName)
            .sorted()
            .collect(Collectors.toList());
        // Result: [Charlie, Eve]
        
        // Pattern 5: Nested grouping
        Map<String, Map<Boolean, List<Person>>> nestedGroup = people.stream()
            .collect(Collectors.groupingBy(
                Person::getDepartment,
                Collectors.partitioningBy(p -> p.getAge() >= 30)
            ));
        
        // Pattern 6: Statistical analysis
        DoubleSummaryStatistics ageStats = people.stream()
            .collect(Collectors.summarizingDouble(Person::getAge));
        
        System.out.println("Average age: " + ageStats.getAverage());
        System.out.println("Min age: " + ageStats.getMin());
        System.out.println("Max age: " + ageStats.getMax());
        
        // ============ PARALLEL STREAMS (use with caution) ============
        
        // Parallel processing for large datasets
        List<Integer> largeList = IntStream.rangeClosed(1, 1_000_000)
                                          .boxed()
                                          .collect(Collectors.toList());
        
        // Sequential sum
        long start1 = System.currentTimeMillis();
        long sum1_sequential = largeList.stream()
                                       .mapToLong(Integer::longValue)
                                       .sum();
        long end1 = System.currentTimeMillis();
        
        // Parallel sum
        long start2 = System.currentTimeMillis();
        long sum2_parallel = largeList.parallelStream()
                                     .mapToLong(Integer::longValue)
                                     .sum();
        long end2 = System.currentTimeMillis();
        
        System.out.println("Sequential: " + (end1 - start1) + "ms");
        System.out.println("Parallel: " + (end2 - start2) + "ms");
        
        // ============ PERFORMANCE CONSIDERATIONS ============
        
        /*
        WHEN TO USE STREAMS:
        - Data transformation pipelines
        - Filtering and mapping operations
        - Complex aggregations
        - Readable, functional-style code
        
        WHEN TO AVOID STREAMS:
        - Simple iterations where traditional loops are clearer
        - Performance-critical code (streams have overhead)
        - Debugging complex pipelines can be harder
        - Very small datasets (overhead not worth it)
        
        PERFORMANCE TIPS:
        - Use primitive streams (IntStream, LongStream, DoubleStream) to avoid boxing
        - Consider parallel streams for CPU-intensive operations on large datasets
        - Chain operations efficiently (filter before map, limit early)
        - Use collect() wisely - some collectors are more efficient than others
        */
    }
    
    // Helper class for examples
    static class Person {
        private String name;
        private int age;
        private String department;
        
        public Person(String name, int age, String department) {
            this.name = name;
            this.age = age;
            this.department = department;
        }
        
        public String getName() { return name; }
        public int getAge() { return age; }
        public String getDepartment() { return department; }
        
        @Override
        public String toString() {
            return name + "(" + age + ", " + department + ")";
        }
    }
}