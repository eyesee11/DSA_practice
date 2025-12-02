package module5;

import utils.TestHelper;
import java.util.*;

// Module 5: Heaps & Priority Queues
//
// Heap: complete binary tree with heap property
// Min Heap: parent ≤ children | Max Heap: parent ≥ children
//
// Array-based: parent(i) = (i-1)/2, left(i) = 2i+1, right(i) = 2i+2
//
// Operations: Insert O(log n), Extract O(log n), Peek O(1), Build O(n)
public class Heaps {
    
    // Min Heap Implementation
    
    static class MinHeap {
        private List<Integer> heap;
        
        public MinHeap() {
            heap = new ArrayList<>();
        }
        
        public MinHeap(int[] arr) {
            heap = new ArrayList<>();
            for (int val : arr) heap.add(val);
            buildHeap();
        }
        
        // Get parent, left, right indices
        private int parent(int i) { return (i - 1) / 2; }
        private int left(int i) { return 2 * i + 1; }
        private int right(int i) { return 2 * i + 2; }
        
        // Insert element - add at end then bubble up
        // Time: O(log n)
        public void insert(int val) {
            heap.add(val);
            heapifyUp(heap.size() - 1);
        }
        
        private void heapifyUp(int i) {
            while (i > 0 && heap.get(parent(i)) > heap.get(i)) {
                swap(i, parent(i));
                i = parent(i);
            }
        }
        
        // Extract min - remove root, replace with last, bubble down
        // Time: O(log n)
        public int extractMin() {
            if (heap.isEmpty()) throw new NoSuchElementException("Heap is empty");
            
            int min = heap.get(0);
            int last = heap.remove(heap.size() - 1);
            
            if (!heap.isEmpty()) {
                heap.set(0, last);
                heapifyDown(0);
            }
            
            return min;
        }
        
        private void heapifyDown(int i) {
            int smallest = i;
            int l = left(i);
            int r = right(i);
            
            if (l < heap.size() && heap.get(l) < heap.get(smallest)) {
                smallest = l;
            }
            
            if (r < heap.size() && heap.get(r) < heap.get(smallest)) {
                smallest = r;
            }
            
            if (smallest != i) {
                swap(i, smallest);
                heapifyDown(smallest);
            }
        }
        
        // Get min without removing - O(1)
        public int peek() {
            if (heap.isEmpty()) throw new NoSuchElementException("Heap is empty");
            return heap.get(0);
        }
        
        // Build heap from array - O(n), not O(n log n)!
        // Start from last non-leaf, heapify down
        private void buildHeap() {
            for (int i = heap.size() / 2 - 1; i >= 0; i--) {
                heapifyDown(i);
            }
        }
        
        private void swap(int i, int j) {
            int temp = heap.get(i);
            heap.set(i, heap.get(j));
            heap.set(j, temp);
        }
        
        public int size() { return heap.size(); }
        public boolean isEmpty() { return heap.isEmpty(); }
        
        @Override
        public String toString() {
            return heap.toString();
        }
    }
    
    // Max Heap - parent ≥ children
    static class MaxHeap {
        private List<Integer> heap;
        
        public MaxHeap() {
            heap = new ArrayList<>();
        }
        
        private int parent(int i) { return (i - 1) / 2; }
        private int left(int i) { return 2 * i + 1; }
        private int right(int i) { return 2 * i + 2; }
        
        public void insert(int val) {
            heap.add(val);
            heapifyUp(heap.size() - 1);
        }
        
        private void heapifyUp(int i) {
            while (i > 0 && heap.get(parent(i)) < heap.get(i)) {
                swap(i, parent(i));
                i = parent(i);
            }
        }
        
        public int extractMax() {
            if (heap.isEmpty()) throw new NoSuchElementException();
            
            int max = heap.get(0);
            int last = heap.remove(heap.size() - 1);
            
            if (!heap.isEmpty()) {
                heap.set(0, last);
                heapifyDown(0);
            }
            
            return max;
        }
        
        private void heapifyDown(int i) {
            int largest = i;
            int l = left(i);
            int r = right(i);
            
            if (l < heap.size() && heap.get(l) > heap.get(largest)) {
                largest = l;
            }
            
            if (r < heap.size() && heap.get(r) > heap.get(largest)) {
                largest = r;
            }
            
            if (largest != i) {
                swap(i, largest);
                heapifyDown(largest);
            }
        }
        
        public int peek() {
            if (heap.isEmpty()) throw new NoSuchElementException();
            return heap.get(0);
        }
        
        private void swap(int i, int j) {
            int temp = heap.get(i);
            heap.set(i, heap.get(j));
            heap.set(j, temp);
        }
        
        public int size() { return heap.size(); }
        public boolean isEmpty() { return heap.isEmpty(); }
    }
    
    // Heap Sort - in-place sorting using max heap
    // Build heap, swap root with last, heapify, repeat
    // Time: O(n log n), Space: O(1) - unstable sort
    public static void heapSort(int[] arr) {
        int n = arr.length;
        
        // Build max heap
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapifyArray(arr, n, i);
        }
        
        // Extract elements one by one
        for (int i = n - 1; i > 0; i--) {
            // Move current root to end
            swap(arr, 0, i);
            
            // Heapify reduced heap
            heapifyArray(arr, i, 0);
        }
    }
    
    private static void heapifyArray(int[] arr, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;
        
        if (left < n && arr[left] > arr[largest]) {
            largest = left;
        }
        
        if (right < n && arr[right] > arr[largest]) {
            largest = right;
        }
        
        if (largest != i) {
            swap(arr, i, largest);
            heapifyArray(arr, n, largest);
        }
    }
    
    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    
    // K largest using min heap of size k
    // Keep top k, smallest of those is at heap top
    // Time: O(n log k), Space: O(k)
    public static List<Integer> kLargest(int[] arr, int k) {
        MinHeap minHeap = new MinHeap();
        
        for (int num : arr) {
            if (minHeap.size() < k) {
                minHeap.insert(num);
            } else if (num > minHeap.peek()) {
                minHeap.extractMin();
                minHeap.insert(num);
            }
        }
        
        List<Integer> result = new ArrayList<>();
        while (!minHeap.isEmpty()) {
            result.add(minHeap.extractMin());
        }
        Collections.reverse(result);
        return result;
    }
    
    // K smallest using max heap of size k
    public static List<Integer> kSmallest(int[] arr, int k) {
        MaxHeap maxHeap = new MaxHeap();
        
        for (int num : arr) {
            if (maxHeap.size() < k) {
                maxHeap.insert(num);
            } else if (num < maxHeap.peek()) {
                maxHeap.extractMax();
                maxHeap.insert(num);
            }
        }
        
        List<Integer> result = new ArrayList<>();
        while (!maxHeap.isEmpty()) {
            result.add(maxHeap.extractMax());
        }
        return result;
    }
    
    // Median in stream using two heaps
    // Max heap for smaller half, min heap for larger half
    // Time: O(log n) insert, O(1) median
    static class MedianFinder {
        private MaxHeap smallerHalf; // Max heap
        private MinHeap largerHalf;  // Min heap
        
        public MedianFinder() {
            smallerHalf = new MaxHeap();
            largerHalf = new MinHeap();
        }
        
        public void addNum(int num) {
            // Add to appropriate heap
            if (smallerHalf.isEmpty() || num <= smallerHalf.peek()) {
                smallerHalf.insert(num);
            } else {
                largerHalf.insert(num);
            }
            
            // Balance heaps (size difference ≤ 1)
            if (smallerHalf.size() > largerHalf.size() + 1) {
                largerHalf.insert(smallerHalf.extractMax());
            } else if (largerHalf.size() > smallerHalf.size()) {
                smallerHalf.insert(largerHalf.extractMin());
            }
        }
        
        public double findMedian() {
            if (smallerHalf.size() == largerHalf.size()) {
                return (smallerHalf.peek() + largerHalf.peek()) / 2.0;
            } else {
                return smallerHalf.peek();
            }
        }
    }
    
    // ═══════════════════════════════════════════════════════════════════════════
    // PROBLEM 4: CHECK IF BINARY TREE IS MAX HEAP
    // ═══════════════════════════════════════════════════════════════════════════
    
    /**
     * Verify if binary tree is max heap
     * 
     * Conditions:
     * 1. Complete binary tree
     * 2. Every node ≥ its children
     * 
     * Time: O(n), Space: O(h)
     */
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }
    
    public static boolean isMaxHeap(TreeNode root) {
        int nodeCount = countNodes(root);
        return isCompleteTree(root, 0, nodeCount) && isMaxHeapProperty(root);
    }
    
    private static int countNodes(TreeNode node) {
        if (node == null) return 0;
        return 1 + countNodes(node.left) + countNodes(node.right);
    }
    
    private static boolean isCompleteTree(TreeNode node, int index, int nodeCount) {
        if (node == null) return true;
        if (index >= nodeCount) return false;
        
        return isCompleteTree(node.left, 2 * index + 1, nodeCount) &&
               isCompleteTree(node.right, 2 * index + 2, nodeCount);
    }
    
    private static boolean isMaxHeapProperty(TreeNode node) {
        if (node == null) return true;
        
        if (node.left != null && node.val < node.left.val) return false;
        if (node.right != null && node.val < node.right.val) return false;
        
        return isMaxHeapProperty(node.left) && isMaxHeapProperty(node.right);
    }
    
    // Merge k sorted arrays using min heap
    // Keep min from each array in heap, extract and add next
    // Time: O(n*k log k), Space: O(k)
    static class HeapNode {
        int value;
        int arrayIdx;
        int elemIdx;
        
        HeapNode(int val, int aIdx, int eIdx) {
            value = val;
            arrayIdx = aIdx;
            elemIdx = eIdx;
        }
    }
    
    public static List<Integer> mergeKSortedArrays(int[][] arrays) {
        List<Integer> result = new ArrayList<>();
        PriorityQueue<HeapNode> minHeap = new PriorityQueue<>(
            (a, b) -> a.value - b.value
        );
        
        // Add first element of each array
        for (int i = 0; i < arrays.length; i++) {
            if (arrays[i].length > 0) {
                minHeap.offer(new HeapNode(arrays[i][0], i, 0));
            }
        }
        
        // Extract min and add next element from same array
        while (!minHeap.isEmpty()) {
            HeapNode node = minHeap.poll();
            result.add(node.value);
            
            int nextIdx = node.elemIdx + 1;
            if (nextIdx < arrays[node.arrayIdx].length) {
                minHeap.offer(new HeapNode(
                    arrays[node.arrayIdx][nextIdx],
                    node.arrayIdx,
                    nextIdx
                ));
            }
        }
        
        return result;
    }
    
    // ═══════════════════════════════════════════════════════════════════════════
    // TEST CASES
    // ═══════════════════════════════════════════════════════════════════════════
    
    public static void main(String[] args) {
        TestHelper.printHeader("MODULE 5: HEAPS & PRIORITY QUEUES");
        
        testMinHeap();
        testMaxHeap();
        testHeapSort();
        testKLargestSmallest();
        testMedianFinder();
        testMaxHeapTree();
        
        TestHelper.printSummary();
    }
    
    private static void testMinHeap() {
        TestHelper.printSubheader("Min Heap Operations");
        
        MinHeap minHeap = new MinHeap();
        int[] values = {5, 3, 8, 1, 9, 2};
        
        System.out.println("\n📊 Inserting: " + Arrays.toString(values));
        for (int val : values) {
            minHeap.insert(val);
        }
        
        TestHelper.test("Peek min", 1, minHeap.peek());
        TestHelper.test("Extract min", 1, minHeap.extractMin());
        TestHelper.test("New min", 2, minHeap.peek());
        
        // Build heap from array
        MinHeap heap2 = new MinHeap(new int[]{7, 4, 9, 1, 3});
        TestHelper.test("Build heap - min", 1, heap2.peek());
    }
    
    private static void testMaxHeap() {
        TestHelper.printSubheader("Max Heap Operations");
        
        MaxHeap maxHeap = new MaxHeap();
        for (int val : new int[]{5, 3, 8, 1, 9, 2}) {
            maxHeap.insert(val);
        }
        
        TestHelper.test("Peek max", 9, maxHeap.peek());
        TestHelper.test("Extract max", 9, maxHeap.extractMax());
        TestHelper.test("New max", 8, maxHeap.peek());
    }
    
    private static void testHeapSort() {
        TestHelper.printSubheader("Heap Sort");
        
        int[] arr = {12, 11, 13, 5, 6, 7};
        heapSort(arr);
        TestHelper.testArray("Heap Sort", new int[]{5, 6, 7, 11, 12, 13}, arr);
    }
    
    private static void testKLargestSmallest() {
        TestHelper.printSubheader("K Largest/Smallest Elements");
        
        int[] arr = {7, 10, 4, 3, 20, 15};
        
        List<Integer> largest = kLargest(arr, 3);
        System.out.println("   3 largest: " + largest);
        TestHelper.test("K largest contains 20", true, largest.contains(20));
        
        List<Integer> smallest = kSmallest(arr, 3);
        System.out.println("   3 smallest: " + smallest);
        TestHelper.test("K smallest contains 3", true, smallest.contains(3));
    }
    
    private static void testMedianFinder() {
        TestHelper.printSubheader("Median in Data Stream");
        
        MedianFinder mf = new MedianFinder();
        mf.addNum(1);
        mf.addNum(2);
        TestHelper.test("Median after [1,2]", 1.5, mf.findMedian());
        
        mf.addNum(3);
        TestHelper.test("Median after [1,2,3]", 2.0, mf.findMedian());
        
        System.out.println("   ✓ Two-heap technique working correctly");
    }
    
    private static void testMaxHeapTree() {
        TestHelper.printSubheader("Check if Tree is Max Heap");
        
        TreeNode root = new TreeNode(10);
        root.left = new TreeNode(9);
        root.right = new TreeNode(8);
        root.left.left = new TreeNode(7);
        root.left.right = new TreeNode(6);
        
        TestHelper.test("Valid max heap tree", true, isMaxHeap(root));
        
        root.left.left.val = 15; // Violate heap property
        TestHelper.test("Invalid max heap tree", false, isMaxHeap(root));
    }
}

// Quick reference:
// - Top-K largest → min heap | Top-K smallest → max heap
// - Median in stream → two heaps (max for lower, min for upper)
// - Build heap is O(n), not O(n log n)
// - Heaps for priority access, BST for sorted order
// - Used in: Greedy algorithms, graph algorithms (Dijkstra, Prim's), heap sort
