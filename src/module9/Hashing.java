package module9;

import utils.TestHelper;
import java.util.*;

// Module 9: Hashing
//
// Hash function: key → hash code → index
// Average O(1) insert/search/delete
//
// Collision handling: chaining (linked lists) or open addressing (probing)
// Load factor: n/m, rehash when > 0.75
//
// Use for: fast lookups, duplicate detection, frequency counting, caching
public class Hashing {
    
    // Hash table with chaining
    static class HashTable<K, V> {
        private static class Entry<K, V> {
            K key;
            V value;
            Entry<K, V> next;
            
            Entry(K key, V value) {
                this.key = key;
                this.value = value;
            }
        }
        
        private Entry<K, V>[] table;
        private int size;
        private static final int INITIAL_CAPACITY = 16;
        private static final double LOAD_FACTOR = 0.75;
        
        @SuppressWarnings("unchecked")
        public HashTable() {
            table = new Entry[INITIAL_CAPACITY];
            size = 0;
        }
        
        // Hash function - convert key to index
        // Good hash: uniform distribution, fast computation
        private int hash(K key) {
            return Math.abs(key.hashCode()) % table.length;
        }
        
        // Insert key-value pair - O(1) average, O(n) worst
        public void put(K key, V value) {
            int index = hash(key);
            Entry<K, V> entry = table[index];
            
            // Update if key exists
            while (entry != null) {
                if (entry.key.equals(key)) {
                    entry.value = value;
                    return;
                }
                entry = entry.next;
            }
            
            // Add new entry at beginning of chain
            Entry<K, V> newEntry = new Entry<>(key, value);
            newEntry.next = table[index];
            table[index] = newEntry;
            size++;
            
            // Rehash if load factor exceeded
            if ((double) size / table.length > LOAD_FACTOR) {
                rehash();
            }
        }
        
        // Get value by key - O(1) average
        public V get(K key) {
            int index = hash(key);
            Entry<K, V> entry = table[index];
            
            while (entry != null) {
                if (entry.key.equals(key)) {
                    return entry.value;
                }
                entry = entry.next;
            }
            
            return null;
        }
        
        // Remove key-value pair - O(1) average, O(n) worst
        public boolean remove(K key) {
            int index = hash(key);
            Entry<K, V> entry = table[index];
            Entry<K, V> prev = null;
            
            while (entry != null) {
                if (entry.key.equals(key)) {
                    if (prev == null) {
                        table[index] = entry.next;
                    } else {
                        prev.next = entry.next;
                    }
                    size--;
                    return true;
                }
                prev = entry;
                entry = entry.next;
            }
            
            return false;
        }
        
        // Rehash - resize table when load factor exceeded, O(n)
        @SuppressWarnings("unchecked")
        private void rehash() {
            Entry<K, V>[] oldTable = table;
            table = new Entry[oldTable.length * 2];
            size = 0;
            
            for (Entry<K, V> entry : oldTable) {
                while (entry != null) {
                    put(entry.key, entry.value);
                    entry = entry.next;
                }
            }
        }
        
        public int size() { return size; }
        public boolean containsKey(K key) { return get(key) != null; }
    }
    
    // Open addressing - linear probing
    static class LinearProbingHashTable {
        private int[] keys;
        private String[] values;
        private int size;
        private int capacity;
        private static final int DELETED = Integer.MIN_VALUE;
        
        public LinearProbingHashTable(int capacity) {
            this.capacity = capacity;
            keys = new int[capacity];
            values = new String[capacity];
            Arrays.fill(keys, -1);
        }
        
        private int hash(int key) {
            return Math.abs(key) % capacity;
        }
        
        // Put with linear probing - if collision, try next slot
        public void put(int key, String value) {
            int index = hash(key);
            
            while (keys[index] != -1 && keys[index] != DELETED && keys[index] != key) {
                index = (index + 1) % capacity;
            }
            
            if (keys[index] == -1 || keys[index] == DELETED) {
                size++;
            }
            
            keys[index] = key;
            values[index] = value;
        }
        
        public String get(int key) {
            int index = hash(key);
            
            while (keys[index] != -1) {
                if (keys[index] == key) {
                    return values[index];
                }
                index = (index + 1) % capacity;
            }
            
            return null;
        }
        
        public void remove(int key) {
            int index = hash(key);
            
            while (keys[index] != -1) {
                if (keys[index] == key) {
                    keys[index] = DELETED;
                    values[index] = null;
                    size--;
                    return;
                }
                index = (index + 1) % capacity;
            }
        }
    }
    
    // Two sum - find pair that sums to target using HashMap
    // Time: O(n), Space: O(n)
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }
            map.put(nums[i], i);
        }
        
        return new int[]{-1, -1};
    }
    
    // First non-repeating char - frequency map + scan
    // Time: O(n), Space: O(1) for limited charset
    public static char firstNonRepeating(String s) {
        Map<Character, Integer> freq = new LinkedHashMap<>();
        
        for (char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        
        for (char c : s.toCharArray()) {
            if (freq.get(c) == 1) {
                return c;
            }
        }
        
        return '\0';
    }
    
    // Group anagrams - sort each string as key
    // Time: O(n × k log k), Space: O(n) where k = avg string length
    public static List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        
        for (String s : strs) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            
            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(s);
        }
        
        return new ArrayList<>(map.values());
    }
    
    // Longest consecutive sequence - use HashSet for O(1) lookup
    // Time: O(n), Space: O(n)
    public static int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        
        int maxLen = 0;
        
        for (int num : nums) {
            // Only start counting from sequence beginning
            if (!set.contains(num - 1)) {
                int current = num;
                int len = 1;
                
                while (set.contains(current + 1)) {
                    current++;
                    len++;
                }
                
                maxLen = Math.max(maxLen, len);
            }
        }
        
        return maxLen;
    }
    
    // Subarray sum equals k - prefix sum + HashMap
    // If prefixSum[j] - prefixSum[i] = k, subarray[i+1...j] sums to k
    // Time: O(n), Space: O(n)
    public static int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> prefixSumCount = new HashMap<>();
        prefixSumCount.put(0, 1); // Empty prefix
        
        int count = 0, sum = 0;
        
        for (int num : nums) {
            sum += num;
            
            // Check if (sum - k) exists
            if (prefixSumCount.containsKey(sum - k)) {
                count += prefixSumCount.get(sum - k);
            }
            
            prefixSumCount.put(sum, prefixSumCount.getOrDefault(sum, 0) + 1);
        }
        
        return count;
    }
    
    // LRU Cache - Least Recently Used, O(1) get/put
    // HashMap for O(1) lookup + doubly linked list for LRU order
    static class LRUCache {
        class Node {
            int key, value;
            Node prev, next;
            
            Node(int k, int v) { key = k; value = v; }
        }
        
        private Map<Integer, Node> cache;
        private int capacity;
        private Node head, tail;
        
        public LRUCache(int capacity) {
            this.capacity = capacity;
            cache = new HashMap<>();
            
            head = new Node(0, 0);
            tail = new Node(0, 0);
            head.next = tail;
            tail.prev = head;
        }
        
        public int get(int key) {
            if (!cache.containsKey(key)) return -1;
            
            Node node = cache.get(key);
            remove(node);
            addToHead(node);
            return node.value;
        }
        
        public void put(int key, int value) {
            if (cache.containsKey(key)) {
                Node node = cache.get(key);
                node.value = value;
                remove(node);
                addToHead(node);
            } else {
                if (cache.size() == capacity) {
                    Node lru = tail.prev;
                    remove(lru);
                    cache.remove(lru.key);
                }
                
                Node newNode = new Node(key, value);
                cache.put(key, newNode);
                addToHead(newNode);
            }
        }
        
        private void remove(Node node) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
        }
        
        private void addToHead(Node node) {
            node.next = head.next;
            node.prev = head;
            head.next.prev = node;
            head.next = node;
        }
    }
    
    // ═══════════════════════════════════════════════════════════════════════════
    // PROBLEM 7: TOP K FREQUENT ELEMENTS
    // ═══════════════════════════════════════════════════════════════════════════
    
    /**
     * Find k most frequent elements
     * 
     * Approach: HashMap + Bucket sort
     * Time: O(n), Space: O(n)
     */
    public static List<Integer> topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }
        
        // Bucket sort by frequency
        List<Integer>[] buckets = new List[nums.length + 1];
        for (int key : freq.keySet()) {
            int frequency = freq.get(key);
            if (buckets[frequency] == null) {
                buckets[frequency] = new ArrayList<>();
            }
            buckets[frequency].add(key);
        }
        
        List<Integer> result = new ArrayList<>();
        for (int i = buckets.length - 1; i >= 0 && result.size() < k; i--) {
            if (buckets[i] != null) {
                result.addAll(buckets[i]);
            }
        }
        
        return result;
    }
    
    // ═══════════════════════════════════════════════════════════════════════════
    // PROBLEM 8: ISOMORPHIC STRINGS
    // ═══════════════════════════════════════════════════════════════════════════
    
    /**
     * Check if two strings are isomorphic (one-to-one character mapping)
     * 
     * Example: "egg" and "add" → true (e→a, g→d)
     * 
     * Time: O(n), Space: O(1) - limited charset
     */
    public static boolean isIsomorphic(String s, String t) {
        if (s.length() != t.length()) return false;
        
        Map<Character, Character> mapS = new HashMap<>();
        Map<Character, Character> mapT = new HashMap<>();
        
        for (int i = 0; i < s.length(); i++) {
            char c1 = s.charAt(i);
            char c2 = t.charAt(i);
            
            if (mapS.containsKey(c1)) {
                if (mapS.get(c1) != c2) return false;
            } else {
                mapS.put(c1, c2);
            }
            
            if (mapT.containsKey(c2)) {
                if (mapT.get(c2) != c1) return false;
            } else {
                mapT.put(c2, c1);
            }
        }
        
        return true;
    }
    
    // ═══════════════════════════════════════════════════════════════════════════
    // TEST CASES
    // ═══════════════════════════════════════════════════════════════════════════
    
    public static void main(String[] args) {
        TestHelper.printHeader("MODULE 9: HASHING");
        
        testHashTable();
        testHashingProblems();
        testLRUCache();
        
        TestHelper.printSummary();
    }
    
    private static void testHashTable() {
        TestHelper.printSubheader("Hash Table Implementation");
        
        HashTable<String, Integer> ht = new HashTable<>();
        ht.put("one", 1);
        ht.put("two", 2);
        ht.put("three", 3);
        
        TestHelper.test("Get 'two'", 2, ht.get("two"));
        TestHelper.test("Size", 3, ht.size());
        
        ht.remove("two");
        TestHelper.test("After remove 'two'", null, ht.get("two"));
        TestHelper.test("Size after remove", 2, ht.size());
        
        // Linear Probing
        LinearProbingHashTable lp = new LinearProbingHashTable(10);
        lp.put(1, "one");
        lp.put(11, "eleven"); // Collision with 1
        
        TestHelper.test("Linear probing get(1)", "one", lp.get(1));
        TestHelper.test("Linear probing get(11)", "eleven", lp.get(11));
    }
    
    private static void testHashingProblems() {
        TestHelper.printSubheader("Hashing Problems");
        
        // Two Sum
        int[] nums = {2, 7, 11, 15};
        TestHelper.testArray("Two Sum (target=9)", new int[]{0, 1}, 
                            twoSum(nums, 9));
        
        // First Non-Repeating
        TestHelper.test("First non-repeating", 'f', 
                       firstNonRepeating("leetcode"));
        
        // Group Anagrams
        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};
        List<List<String>> anagrams = groupAnagrams(strs);
        TestHelper.test("Group Anagrams count", 3, anagrams.size());
        
        // Longest Consecutive
        TestHelper.test("Longest consecutive", 4, 
                       longestConsecutive(new int[]{100, 4, 200, 1, 3, 2}));
        
        // Subarray Sum
        TestHelper.test("Subarray sum = 7", 2, 
                       subarraySum(new int[]{1, 1, 1, 2, 3, 2}, 7));
        
        // Top K Frequent
        List<Integer> topK = topKFrequent(new int[]{1,1,1,2,2,3}, 2);
        System.out.println("   Top 2 frequent: " + topK);
        TestHelper.test("Top K contains 1", true, topK.contains(1));
        
        // Isomorphic
        TestHelper.test("Isomorphic strings", true, 
                       isIsomorphic("egg", "add"));
    }
    
    private static void testLRUCache() {
        TestHelper.printSubheader("LRU Cache");
        
        LRUCache cache = new LRUCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        TestHelper.test("Get 1", 1, cache.get(1));
        
        cache.put(3, 3); // Evicts key 2
        TestHelper.test("Get 2 (evicted)", -1, cache.get(2));
        
        cache.put(4, 4); // Evicts key 1
        TestHelper.test("Get 1 (evicted)", -1, cache.get(1));
        TestHelper.test("Get 3", 3, cache.get(3));
        TestHelper.test("Get 4", 4, cache.get(4));
    }
}

// Quick reference:
// Hash table: O(1) average for insert/search/delete
// Collision: chaining (linked lists) or open addressing (probing)
// Patterns: frequency map, complement map (two sum), prefix sum, duplicate detection
// LRU cache: HashMap + doubly linked list for O(1) operations
// Course complete! You've covered all 9 modules - keep practicing!
