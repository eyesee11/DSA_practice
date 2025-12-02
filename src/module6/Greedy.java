package module6;

import utils.TestHelper;
import java.util.*;

// Module 6: Greedy Algorithms
//
// Greedy: make locally optimal choice at each step
// Works when: optimal substructure + greedy choice property
// Fast (usually O(n log n)) but needs proof of correctness
public class Greedy {
    
    // Fractional Knapsack - can take fractions, so greedy works
    // Sort by value/weight ratio, take items greedily
    // Time: O(n log n), Space: O(1)
    public static double fractionalKnapsack(int capacity, Item[] items) {
        Arrays.sort(items, (a, b) -> 
            Double.compare((double)b.value/b.weight, (double)a.value/a.weight)
        );
        
        double totalValue = 0.0;
        
        for (Item item : items) {
            if (capacity >= item.weight) {
                capacity -= item.weight;
                totalValue += item.value;
            } else {
                totalValue += item.value * ((double)capacity / item.weight);
                break;
            }
        }
        
        return totalValue;
    }
    
    // Job Scheduling with Deadlines
    // Sort by profit, schedule if slot available
    // Time: O(n²), Space: O(n)
    public static int jobScheduling(Job[] jobs) {
        Arrays.sort(jobs, (a, b) -> b.profit - a.profit);
        
        int maxDeadline = 0;
        for (Job job : jobs) {
            maxDeadline = Math.max(maxDeadline, job.deadline);
        }
        
        char[] schedule = new char[maxDeadline];
        Arrays.fill(schedule, '-');
        
        int totalProfit = 0;
        
        for (Job job : jobs) {
            for (int slot = job.deadline - 1; slot >= 0; slot--) {
                if (schedule[slot] == '-') {
                    schedule[slot] = job.id;
                    totalProfit += job.profit;
                    break;
                }
            }
        }
        
        return totalProfit;
    }
    
    // Interval Scheduling - max non-overlapping intervals
    // Sort by end time, pick earliest ending
    // Time: O(n log n), Space: O(1)
    static class Interval {
        int start, end;
        Interval(int s, int e) { start = s; end = e; }
    }
    
    public static int intervalScheduling(Interval[] intervals) {
        Arrays.sort(intervals, (a, b) -> a.end - b.end);
        
        int count = 1;
        int lastEnd = intervals[0].end;
        
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i].start >= lastEnd) {
                count++;
                lastEnd = intervals[i].end;
            }
        }
        
        return count;
    }
    
    // Huffman Coding - optimal prefix codes for compression
    // Build tree using min heap, lowest frequency nodes combined first
    // Time: O(n log n), Space: O(n)
    static class HuffmanNode implements Comparable<HuffmanNode> {
        char ch;
        int freq;
        HuffmanNode left, right;
        
        HuffmanNode(char ch, int freq) {
            this.ch = ch;
            this.freq = freq;
        }
        
        @Override
        public int compareTo(HuffmanNode other) {
            return this.freq - other.freq;
        }
    }
    
    public static HuffmanNode buildHuffmanTree(char[] chars, int[] freqs) {
        PriorityQueue<HuffmanNode> pq = new PriorityQueue<>();
        
        for (int i = 0; i < chars.length; i++) {
            pq.offer(new HuffmanNode(chars[i], freqs[i]));
        }
        
        while (pq.size() > 1) {
            HuffmanNode left = pq.poll();
            HuffmanNode right = pq.poll();
            
            HuffmanNode parent = new HuffmanNode('\0', left.freq + right.freq);
            parent.left = left;
            parent.right = right;
            
            pq.offer(parent);
        }
        
        return pq.poll();
    }
    
    // Activity Selection - max activities with one resource
    // Time: O(n log n), Space: O(1)
    static class Activity {
        int start, finish;
        Activity(int s, int f) { start = s; finish = f; }
    }
    
    public static int activitySelection(Activity[] activities) {
        Arrays.sort(activities, (a, b) -> a.finish - b.finish);
        
        int count = 1;
        int lastFinish = activities[0].finish;
        
        for (int i = 1; i < activities.length; i++) {
            if (activities[i].start >= lastFinish) {
                count++;
                lastFinish = activities[i].finish;
            }
        }
        
        return count;
    }
    
    // Test cases
    public static void main(String[] args) {
        TestHelper.printHeader("MODULE 6: GREEDY ALGORITHMS");
        
        testFractionalKnapsack();
        testJobScheduling();
        testIntervalScheduling();
        testActivitySelection();
        
        TestHelper.printSummary();
    }
    
    private static void testFractionalKnapsack() {
        TestHelper.printSubheader("Fractional Knapsack");
        
        Item[] items = {
            new Item(60, 10), new Item(100, 20), new Item(120, 30)
        };
        TestHelper.test("Fractional Knapsack (cap=50)", 240.0, 
                       fractionalKnapsack(50, items));
    }
    
    private static void testJobScheduling() {
        TestHelper.printSubheader("Job Scheduling");
        
        Job[] jobs = {
            new Job('a', 2, 100), new Job('b', 1, 19),
            new Job('c', 2, 27), new Job('d', 1, 25),
            new Job('e', 3, 15)
        };
        TestHelper.test("Job Scheduling", 142, jobScheduling(jobs));
    }
    
    private static void testIntervalScheduling() {
        TestHelper.printSubheader("Interval Scheduling");
        
        Interval[] intervals = {
            new Interval(1, 3), new Interval(2, 4),
            new Interval(3, 5), new Interval(0, 6),
            new Interval(5, 7), new Interval(8, 9)
        };
        TestHelper.test("Interval Scheduling", 4, intervalScheduling(intervals));
    }
    
    private static void testActivitySelection() {
        TestHelper.printSubheader("Activity Selection");
        
        Activity[] activities = {
            new Activity(1, 2), new Activity(3, 4),
            new Activity(0, 6), new Activity(5, 7),
            new Activity(8, 9), new Activity(5, 9)
        };
        TestHelper.test("Activity Selection", 4, activitySelection(activities));
    }
}

// Helper classes
class Item {
    int value, weight;
    Item(int v, int w) { value = v; weight = w; }
}

class Job {
    char id;
    int deadline, profit;
    Job(char i, int d, int p) { id = i; deadline = d; profit = p; }
}

// Quick reference:
// Greedy: locally optimal → globally optimal (fast but needs proof)
// Examples: activity selection, Huffman coding, Dijkstra
// Pattern: sort by some criteria, pick greedily
