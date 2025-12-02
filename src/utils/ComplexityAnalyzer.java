package utils;

// Utility for analyzing time and space complexity
// Measures performance and helps understand how algorithms scale
public class ComplexityAnalyzer {
    
    // Measures how long a code block takes
    public static void measureTime(String description, Runnable operation) {
        long startTime = System.nanoTime();
        operation.run();
        long endTime = System.nanoTime();
        double duration = (endTime - startTime) / 1_000_000.0;
        
        System.out.printf("⏱️  %s: %.3f ms%n", description, duration);
    }
    
    // Measures memory usage of a code block
    public static void measureMemory(String description, Runnable operation) {
        Runtime runtime = Runtime.getRuntime();
        runtime.gc();
        
        long memoryBefore = runtime.totalMemory() - runtime.freeMemory();
        operation.run();
        long memoryAfter = runtime.totalMemory() - runtime.freeMemory();
        
        long memoryUsed = memoryAfter - memoryBefore;
        System.out.printf("💾 %s: %.2f KB%n", description, memoryUsed / 1024.0);
    }
    
    // Compare timing of two approaches
    public static void compareApproaches(String approach1Name, Runnable operation1,
                                        String approach2Name, Runnable operation2) {
        System.out.println("\n📊 Complexity Comparison:");
        System.out.println("─".repeat(50));
        
        measureTime(approach1Name, operation1);
        measureTime(approach2Name, operation2);
        
        System.out.println("─".repeat(50));
    }
    
    // Check growth rate by testing with different input sizes
    public static void analyzeGrowthRate(String algorithmName, 
                                        java.util.function.IntConsumer operation,
                                        int[] sizes) {
        System.out.println("\n📈 Growth Rate Analysis: " + algorithmName);
        System.out.println("─".repeat(50));
        System.out.printf("%-15s | %-15s%n", "Input Size", "Time (ms)");
        System.out.println("─".repeat(50));
        
        for (int size : sizes) {
            long startTime = System.nanoTime();
            operation.accept(size);
            long endTime = System.nanoTime();
            double duration = (endTime - startTime) / 1_000_000.0;
            
            System.out.printf("%-15d | %-15.3f%n", size, duration);
        }
        System.out.println("─".repeat(50));
    }
    
    // Print complexity info
    public static void printComplexityInfo(String algorithm, String timeComplexity, 
                                          String spaceComplexity, String notes) {
        System.out.println("\n🎯 Complexity Analysis: " + algorithm);
        System.out.println("─".repeat(50));
        System.out.println("⏰ Time Complexity:  " + timeComplexity);
        System.out.println("💾 Space Complexity: " + spaceComplexity);
        if (notes != null && !notes.isEmpty()) {
            System.out.println("📝 Notes: " + notes);
        }
        System.out.println("─".repeat(50));
    }
}

// This uses the strategy pattern - pass different algorithms as Runnable/Consumer
// Used across modules to compare brute force vs optimized solutions
