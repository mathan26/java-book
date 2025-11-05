package com.example.corejava.string;

/**
 * String Handling Examples
 * 
 * Demonstrates String handling:
 * - String immutability
 * - String pool
 * - String, StringBuffer, StringBuilder
 * - String methods
 * - Performance considerations
 */
public class StringHandlingExamples {
    
    public static void main(String[] args) {
        System.out.println("=== String Handling Examples ===\n");
        
        // Example 1: String immutability
        example1_StringImmutability();
        
        // Example 2: String pool
        example2_StringPool();
        
        // Example 3: String vs StringBuffer vs StringBuilder
        example3_StringVsBufferVsBuilder();
        
        // Example 4: String methods
        example4_StringMethods();
        
        // Example 5: Performance comparison
        example5_PerformanceComparison();
        
        // Example 6: String concatenation
        example6_StringConcatenation();
    }
    
    /**
     * Example 1: String immutability
     */
    private static void example1_StringImmutability() {
        System.out.println("Example 1: String Immutability");
        System.out.println("-----------------------------");
        
        String str = "Hello";
        System.out.println("Original: " + str);
        System.out.println("Hash code: " + str.hashCode());
        
        // String operations return new String objects
        String modified = str.concat(" World");
        System.out.println("After concat: " + modified);
        System.out.println("Original unchanged: " + str);
        System.out.println("Hash code: " + str.hashCode());
        
        // Original string is not modified
        str = str.toUpperCase();
        System.out.println("After toUpperCase: " + str);
        System.out.println("New hash code: " + str.hashCode());
        
        System.out.println();
    }
    
    /**
     * Example 2: String pool
     */
    private static void example2_StringPool() {
        System.out.println("Example 2: String Pool");
        System.out.println("---------------------");
        
        // String literals go to string pool
        String str1 = "Hello";
        String str2 = "Hello";
        System.out.println("str1 == str2 (string pool): " + (str1 == str2));
        System.out.println("str1.equals(str2): " + str1.equals(str2));
        
        // new String() creates new object
        String str3 = new String("Hello");
        System.out.println("str1 == str3 (new object): " + (str1 == str3));
        System.out.println("str1.equals(str3): " + str1.equals(str3));
        
        // intern() adds to pool or returns existing
        String str4 = str3.intern();
        System.out.println("str1 == str4 (after intern): " + (str1 == str4));
        
        System.out.println();
    }
    
    /**
     * Example 3: String vs StringBuffer vs StringBuilder
     */
    private static void example3_StringVsBufferVsBuilder() {
        System.out.println("Example 3: String vs StringBuffer vs StringBuilder");
        System.out.println("--------------------------------------------------");
        
        // String - Immutable
        String str = "Hello";
        str = str + " World";
        System.out.println("String: " + str);
        
        // StringBuffer - Mutable, Thread-safe
        StringBuffer buffer = new StringBuffer("Hello");
        buffer.append(" World");
        buffer.append("!");
        System.out.println("StringBuffer: " + buffer);
        System.out.println("StringBuffer is thread-safe: Yes");
        
        // StringBuilder - Mutable, Not thread-safe, Faster
        StringBuilder builder = new StringBuilder("Hello");
        builder.append(" World");
        builder.append("!");
        System.out.println("StringBuilder: " + builder);
        System.out.println("StringBuilder is thread-safe: No");
        
        System.out.println();
    }
    
    /**
     * Example 4: String methods
     */
    private static void example4_StringMethods() {
        System.out.println("Example 4: String Methods");
        System.out.println("-----------------------");
        
        String str = "  Hello World  ";
        
        System.out.println("Original: '" + str + "'");
        System.out.println("Length: " + str.length());
        System.out.println("Trim: '" + str.trim() + "'");
        System.out.println("To uppercase: " + str.toUpperCase());
        System.out.println("To lowercase: " + str.toLowerCase());
        System.out.println("Substring(2, 7): " + str.substring(2, 7));
        System.out.println("Contains 'World': " + str.contains("World"));
        System.out.println("Starts with 'Hello': " + str.startsWith("Hello"));
        System.out.println("Ends with 'World': " + str.endsWith("World"));
        System.out.println("Index of 'World': " + str.indexOf("World"));
        System.out.println("Replace 'World' with 'Java': " + str.replace("World", "Java"));
        System.out.println("Split by space: " + java.util.Arrays.toString(str.trim().split(" ")));
        
        System.out.println();
    }
    
    /**
     * Example 5: Performance comparison
     */
    private static void example5_PerformanceComparison() {
        System.out.println("Example 5: Performance Comparison");
        System.out.println("---------------------------------");
        
        int iterations = 10000;
        
        // String concatenation (slow - creates new objects)
        long start = System.currentTimeMillis();
        String result1 = "";
        for (int i = 0; i < iterations; i++) {
            result1 += "a";
        }
        long stringTime = System.currentTimeMillis() - start;
        
        // StringBuffer (faster, thread-safe)
        start = System.currentTimeMillis();
        StringBuffer buffer = new StringBuffer();
        for (int i = 0; i < iterations; i++) {
            buffer.append("a");
        }
        long bufferTime = System.currentTimeMillis() - start;
        
        // StringBuilder (fastest, not thread-safe)
        start = System.currentTimeMillis();
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < iterations; i++) {
            builder.append("a");
        }
        long builderTime = System.currentTimeMillis() - start;
        
        System.out.println("String concatenation: " + stringTime + "ms");
        System.out.println("StringBuffer: " + bufferTime + "ms");
        System.out.println("StringBuilder: " + builderTime + "ms");
        System.out.println("StringBuilder is fastest for single-threaded operations");
        
        System.out.println();
    }
    
    /**
     * Example 6: String concatenation
     */
    private static void example6_StringConcatenation() {
        System.out.println("Example 6: String Concatenation");
        System.out.println("------------------------------");
        
        // Using + operator
        String str1 = "Hello";
        String str2 = "World";
        String result1 = str1 + " " + str2;
        System.out.println("Using + operator: " + result1);
        
        // Using concat()
        String result2 = str1.concat(" ").concat(str2);
        System.out.println("Using concat(): " + result2);
        
        // Using StringBuilder
        StringBuilder sb = new StringBuilder();
        sb.append(str1).append(" ").append(str2);
        System.out.println("Using StringBuilder: " + sb.toString());
        
        // Using StringBuffer (thread-safe)
        StringBuffer buffer = new StringBuffer();
        buffer.append(str1).append(" ").append(str2);
        System.out.println("Using StringBuffer: " + buffer.toString());
        
        System.out.println();
    }
}

