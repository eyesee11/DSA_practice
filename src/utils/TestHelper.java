package utils;

// Utility for testing and validating algorithm outputs
// Makes it easy to check if your code works correctly
public class TestHelper {
    
    private static int passedTests = 0;
    private static int totalTests = 0;
    
    // Test if actual matches expected
    public static <T> void test(String testName, T expected, T actual) {
        totalTests++;
        boolean passed = (expected == null && actual == null) || 
                        (expected != null && expected.equals(actual));
        
        if (passed) {
            passedTests++;
            System.out.println("✅ PASS: " + testName);
        } else {
            System.out.println("❌ FAIL: " + testName);
            System.out.println("   Expected: " + expected);
            System.out.println("   Actual:   " + actual);
        }
    }
    
    // Test if arrays are equal
    public static void testArray(String testName, int[] expected, int[] actual) {
        totalTests++;
        boolean passed = java.util.Arrays.equals(expected, actual);
        
        if (passed) {
            passedTests++;
            System.out.println("✅ PASS: " + testName);
        } else {
            System.out.println("❌ FAIL: " + testName);
            System.out.println("   Expected: " + java.util.Arrays.toString(expected));
            System.out.println("   Actual:   " + java.util.Arrays.toString(actual));
        }
    }
    
    // Print test summary
    public static void printSummary() {
        System.out.println("\n" + "=".repeat(50));
        System.out.printf("Test Summary: %d/%d passed (%.1f%%)%n", 
                         passedTests, totalTests, 
                         (passedTests * 100.0 / totalTests));
        System.out.println("=".repeat(50));
        resetCounters();
    }
    
    // Reset counters for next set of tests
    public static void resetCounters() {
        passedTests = 0;
        totalTests = 0;
    }
    
    // Print header
    public static void printHeader(String title) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("  " + title);
        System.out.println("=".repeat(50));
    }
    
    // Print subsection header
    public static void printSubheader(String subtitle) {
        System.out.println("\n" + "─".repeat(50));
        System.out.println("  " + subtitle);
        System.out.println("─".repeat(50));
    }
}
