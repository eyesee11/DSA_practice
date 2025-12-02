package module1;

import utils.ComplexityAnalyzer;
import utils.TestHelper;
import java.util.*;

// Module 1: Time & Space Complexity (Lectures 1-8)
// Covers iterative vs recursive approaches with prime factorization, GCD, and circular problems
// Connects to: recursion (used everywhere), trees, backtracking, DP

public class TimeSpaceComplexity {
    
    // Prime Factorization - breaking down numbers into prime factors
    
    // Returns all factors with repeats, like 60 -> [2, 2, 3, 5]
    // O(√n) time, O(log n) space
    // Why √n? Any factor bigger than √n needs a partner smaller than √n
    public static List<Integer> primeFactorizationIterative(int n) {
        List<Integer> factors = new ArrayList<>();
        
        // get all the 2s first
        while (n % 2 == 0) {
            factors.add(2);
            n /= 2;
        }
        
        // now check odd numbers up to √n
        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            while (n % i == 0) {
                factors.add(i);
                n /= i;
            }
        }
        
        // if n is still > 2, it's a prime itself
        if (n > 2) {
            factors.add(n);
        }
        
        return factors;
    }
    
    // Returns unique factors only, like 60 -> [2, 3, 5]
    // Use this when you just want to know which primes divide n
    // O(√n) time, O(k) space where k is number of unique factors
    public static Set<Integer> uniquePrimeFactors(int n) {
        Set<Integer> factors = new HashSet<>();
        
        // check if 2 divides n
        if (n % 2 == 0) {
            factors.add(2);
            while (n % 2 == 0) {
                n /= 2;
            }
        }
        
        // check odd numbers
        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            if (n % i == 0) {
                factors.add(i);
                while (n % i == 0) {
                    n /= i;
                }
            }
        }
        
        // leftover prime
        if (n > 2) {
            factors.add(n);
        }
        
        return factors;
    }
    
    // Same thing but recursive - not as efficient but shows recursion pattern
    // O(√n) time, O(log n) space for call stack
    public static List<Integer> primeFactorizationRecursive(int n) {
        List<Integer> factors = new ArrayList<>();
        primeFactorsHelper(n, 2, factors);
        return factors;
    }
    
    private static void primeFactorsHelper(int n, int divisor, List<Integer> factors) {
        if (n <= 1) return;
        
        if (n % divisor == 0) {
            factors.add(divisor);
            primeFactorsHelper(n / divisor, divisor, factors);
        } else {
            primeFactorsHelper(n, divisor == 2 ? 3 : divisor + 2, factors);
        }
    }
    
    // GCD - finding the greatest common divisor
    
    // Euclidean algorithm, keeps doing a % b until b hits 0
    // Example: GCD(48, 18) -> 48%18=12, 18%12=6, 12%6=0, answer=6
    // O(log min(a,b)) time, O(1) space
    public static int gcdIterative(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
    
    // Same thing recursively - cleaner code
    // O(log min(a,b)) time, O(log min(a,b)) space for recursion
    public static int gcdRecursive(int a, int b) {
        if (b == 0) return a;
        return gcdRecursive(b, a % b);
    }
    
    // LCM using GCD formula: LCM(a, b) = (a × b) / GCD(a, b)
    public static int lcm(int a, int b) {
        return (a * b) / gcdRecursive(a, b);
    }
    
    // Circular distribution - where do you end up after n steps in a circle?
    
    // Brute force: just simulate step by step
    // O(n) time, O(1) space
    public static int distributeIterative(int n, int start, int circleSize) {
        int position = start;
        for (int i = 0; i < n; i++) {
            position = (position + 1) % circleSize;
        }
        return position;
    }
    
    // Smart way: just use math
    // (start + n) % circleSize gives you the answer instantly
    // O(1) time, O(1) space - way better!
    public static int distributeOptimized(int n, int start, int circleSize) {
        return (start + n) % circleSize;
    }
    
    // Recursive version - not practical but shows tail recursion
    // O(n) time, O(n) space (recursion eats memory)
    public static int distributeRecursive(int n, int start, int circleSize) {
        if (n == 0) return start;
        return distributeRecursive(n - 1, (start + 1) % circleSize, circleSize);
    }
    
    // Check if prime - O(√n) time, O(1) space
    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n <= 3) return true;
        if (n % 2 == 0 || n % 3 == 0) return false;
        
        // Check from 5, skipping even numbers
        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0)
                return false;
        }
        return true;
    }
    
    /**
     * PRACTICE 2: Fibonacci (Iterative vs Recursive)
     * 
     * Demonstrates exponential vs linear complexity difference.
     * Prepares for Dynamic Programming (Module 7).
     */
    
    // Naive Recursive: O(2^n) time, O(n) space
    public static int fibonacciRecursive(int n) {
        if (n <= 1) return n;
        return fibonacciRecursive(n - 1) + fibonacciRecursive(n - 2);
    }
    
    // Optimized Iterative: O(n) time, O(1) space
    public static int fibonacciIterative(int n) {
        if (n <= 1) return n;
        int prev = 0, curr = 1;
        for (int i = 2; i <= n; i++) {
            int next = prev + curr;
            prev = curr;
            curr = next;
        }
        return curr;
    }
    
    /**
     * PRACTICE 3: Power function (Binary Exponentiation)
     * 
     * Calculate a^n efficiently using divide and conquer.
     * 
     * Time Complexity: O(log n)
     * Space Complexity: O(log n) recursive, O(1) iterative
     * 
     * Pattern: Divide and Conquer (Module 2)
     */
    public static long powerRecursive(int base, int exp) {
        if (exp == 0) return 1;
        if (exp == 1) return base;
        
        long half = powerRecursive(base, exp / 2);
        if (exp % 2 == 0) {
            return half * half;
        } else {
            return base * half * half;
        }
    }
    
    /**
     * PRACTICE 4: Count digits in a number
     * 
     * Iterative vs Mathematical approach comparison.
     */
    public static int countDigitsIterative(int n) {
        if (n == 0) return 1;
        int count = 0;
        n = Math.abs(n);
        while (n > 0) {
            count++;
            n /= 10;
        }
        return count;
    }
    
    public static int countDigitsMathematical(int n) {
        if (n == 0) return 1;
        return (int) Math.floor(Math.log10(Math.abs(n))) + 1;
    }
    
    /**
     * PRACTICE 5: Reverse a number
     * 
     * Pattern: Digit manipulation appears in many problems
     */
    public static int reverseNumber(int n) {
        int reversed = 0;
        boolean negative = n < 0;
        n = Math.abs(n);
        
        while (n > 0) {
            reversed = reversed * 10 + (n % 10);
            n /= 10;
        }
        
        return negative ? -reversed : reversed;
    }
    
    // Test code
    
    public static void main(String[] args) {
        TestHelper.printHeader("MODULE 1: TIME & SPACE COMPLEXITY ANALYSIS");
        
        TestHelper.printSubheader("Problem 1: Prime Factorization");
        testPrimeFactorization();
        
        TestHelper.printSubheader("Problem 2: GCD (Greatest Common Divisor)");
        testGCD();
        
        TestHelper.printSubheader("Problem 3: Distribute in Circle");
        testDistributeInCircle();
        
        TestHelper.printSubheader("Practice Problems");
        testPracticeProblems();
        
        TestHelper.printSubheader("Complexity Analysis");
        demonstrateComplexity();
        
        TestHelper.printSummary();
    }
    
    private static void testPrimeFactorization() {
        System.out.println("\n🔢 Testing: primeFactorization(60)");
        List<Integer> expected = Arrays.asList(2, 2, 3, 5);
        
        List<Integer> resultIter = primeFactorizationIterative(60);
        List<Integer> resultRec = primeFactorizationRecursive(60);
        
        TestHelper.test("Iterative (with multiplicity): 60 = 2² × 3 × 5", expected, resultIter);
        TestHelper.test("Recursive (with multiplicity): 60 = 2² × 3 × 5", expected, resultRec);
        
        // Test unique factors
        Set<Integer> uniqueExpected = new HashSet<>(Arrays.asList(2, 3, 5));
        Set<Integer> uniqueResult = uniquePrimeFactors(60);
        TestHelper.test("Unique factors: 60 → {2, 3, 5}", uniqueExpected, uniqueResult);
        
        TestHelper.test("Prime number: 17", Arrays.asList(17), primeFactorizationIterative(17));
        TestHelper.test("Power of 2: 16", Arrays.asList(2,2,2,2), primeFactorizationIterative(16));
        TestHelper.test("Unique factors of 16", Set.of(2), uniquePrimeFactors(16));
    }
    
    private static void testGCD() {
        System.out.println("\n🔢 Testing: GCD and LCM");
        
        TestHelper.test("GCD(48, 18) Iterative", 6, gcdIterative(48, 18));
        TestHelper.test("GCD(48, 18) Recursive", 6, gcdRecursive(48, 18));
        TestHelper.test("GCD(100, 50)", 50, gcdRecursive(100, 50));
        TestHelper.test("GCD(17, 19) - Coprime", 1, gcdRecursive(17, 19));
        TestHelper.test("LCM(4, 6)", 12, lcm(4, 6));
    }
    
    private static void testDistributeInCircle() {
        System.out.println("\n🔄 Testing: Distribute in Circle");
        System.out.println("Scenario: 10 items in circle of 7, starting at position 2");
        
        int n = 10, start = 2, size = 7;
        int iterResult = distributeIterative(n, start, size);
        int optResult = distributeOptimized(n, start, size);
        int recResult = distributeRecursive(n, start, size);
        
        TestHelper.test("Iterative approach", 5, iterResult);
        TestHelper.test("Optimized (Formula)", 5, optResult);
        TestHelper.test("Recursive approach", 5, recResult);
    }
    
    private static void testPracticeProblems() {
        TestHelper.test("isPrime(17)", true, isPrime(17));
        TestHelper.test("isPrime(18)", false, isPrime(18));
        TestHelper.test("Fibonacci(10) - Iterative", 55, fibonacciIterative(10));
        TestHelper.test("Power(2, 10)", 1024L, powerRecursive(2, 10));
        TestHelper.test("Count digits in 12345", 5, countDigitsIterative(12345));
        TestHelper.test("Reverse 12345", 54321, reverseNumber(12345));
    }
    
    private static void demonstrateComplexity() {
        System.out.println("\n📊 Comparing Recursive vs Iterative Fibonacci");
        
        // show how exponential vs linear makes a huge difference
        int[] inputs = {10, 15, 20, 25};
        
        ComplexityAnalyzer.analyzeGrowthRate("Iterative Fibonacci", 
            n -> fibonacciIterative(n), inputs);
        
        System.out.println("\n⚠️  Recursive Fibonacci (limited to n=20 - too slow after that)");
        ComplexityAnalyzer.measureTime("Recursive Fib(20)", 
            () -> fibonacciRecursive(20));
        
        System.out.println("\n🔄 Comparing GCD Approaches (large numbers)");
        int a = 123456, b = 789012;
        ComplexityAnalyzer.compareApproaches(
            "GCD Iterative", () -> gcdIterative(a, b),
            "GCD Recursive", () -> gcdRecursive(a, b)
        );
    }
}

// Key takeaways:
// - Iterative vs recursive: pick based on the problem and stack limits
// - Math tricks can turn O(n) into O(1)
// - √n optimization is huge for number problems
// - Modulo math shows up everywhere (hashing, circular arrays, etc.)
// - Knowing complexity helps you choose the right approach
//
// Next up: Module 2 covers problem-solving patterns like two pointers,
// sliding window, and divide & conquer
