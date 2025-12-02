package module4;

import utils.TestHelper;
import java.util.*;

// Module 4: Trees
// Binary Search Trees, AVL Trees, Tree Traversals
//
// Tree basics: root, nodes, leaves, height, depth
// Binary Tree: max 2 children per node
// BST: Left < Node < Right
// AVL: self-balancing BST

// TreeNode for BST/AVL

class TreeNode {
    int val;
    TreeNode left, right;
    int height; // For AVL trees
    
    TreeNode(int val) {
        this.val = val;
        this.left = this.right = null;
        this.height = 1;
    }
}

public class Trees {
    
    // BST Operations
    
    // Insert in BST
    // Time: O(h) - h is height, O(log n) average, O(n) worst
    // Space: O(h)
    public static TreeNode insert(TreeNode root, int val) {
        if (root == null) return new TreeNode(val);
        
        if (val < root.val) {
            root.left = insert(root.left, val);
        } else if (val > root.val) {
            root.right = insert(root.right, val);
        }
        
        return root;
    }
    
    // Search in BST
    // Time: O(h), Space: O(h)
    public static boolean search(TreeNode root, int val) {
        if (root == null) return false;
        if (root.val == val) return true;
        
        if (val < root.val) {
            return search(root.left, val);
        } else {
            return search(root.right, val);
        }
    }
    
    // Delete from BST
    // Three cases:
    // 1. Leaf - just remove it
    // 2. One child - replace with that child
    // 3. Two children - replace with inorder successor
    // Time: O(h), Space: O(h)
    public static TreeNode delete(TreeNode root, int val) {
        if (root == null) return null;
        
        if (val < root.val) {
            root.left = delete(root.left, val);
        } else if (val > root.val) {
            root.right = delete(root.right, val);
        } else {
            // found it!
            
            // case 1 & 2: 0 or 1 child
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;
            
            // Case 3: Node has 2 children
            // Find inorder successor (smallest in right subtree)
            TreeNode successor = findMin(root.right);
            root.val = successor.val;
            root.right = delete(root.right, successor.val);
        }
        
        return root;
    }
    
    private static TreeNode findMin(TreeNode node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }
    
    // Tree Traversals
    
    // Inorder (Left, Root, Right) - gives sorted order for BST
    // Time: O(n), Space: O(h)
    public static List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        inorderHelper(root, result);
        return result;
    }
    
    private static void inorderHelper(TreeNode node, List<Integer> result) {
        if (node == null) return;
        inorderHelper(node.left, result);
        result.add(node.val);
        inorderHelper(node.right, result);
    }
    
    // Preorder (Root, Left, Right) - good for tree copying
    // Time: O(n), Space: O(h)
    public static List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        preorderHelper(root, result);
        return result;
    }
    
    private static void preorderHelper(TreeNode node, List<Integer> result) {
        if (node == null) return;
        result.add(node.val);
        preorderHelper(node.left, result);
        preorderHelper(node.right, result);
    }
    
    // Postorder (Left, Right, Root) - good for tree deletion
    // Time: O(n), Space: O(h)
    public static List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        postorderHelper(root, result);
        return result;
    }
    
    private static void postorderHelper(TreeNode node, List<Integer> result) {
        if (node == null) return;
        postorderHelper(node.left, result);
        postorderHelper(node.right, result);
        result.add(node.val);
    }
    
    // Level order (BFS) - traverse level by level
    // Time: O(n), Space: O(w) where w is max width
    public static List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;
        
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> currentLevel = new ArrayList<>();
            
            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                currentLevel.add(node.val);
                
                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
            
            result.add(currentLevel);
        }
        
        return result;
    }
    
    // Find lowest common ancestor in BST
    // Use BST property: if both < root, go left; if both > root, go right
    // Time: O(h), Space: O(1)
    public static TreeNode lowestCommonAncestor(TreeNode root, int p, int q) {
        if (root == null) return null;
        
        // Both in left subtree
        if (p < root.val && q < root.val) {
            return lowestCommonAncestor(root.left, p, q);
        }
        
        // Both in right subtree
        if (p > root.val && q > root.val) {
            return lowestCommonAncestor(root.right, p, q);
        }
        
        // Split point or one equals root
        return root;
    }
    
    // Find kth smallest in BST
    // Inorder traversal gives sorted order
    // Time: O(h + k), Space: O(h)
    public static int kthSmallest(TreeNode root, int k) {
        int[] result = new int[]{0, 0}; // [count, value]
        kthSmallestHelper(root, k, result);
        return result[1];
    }
    
    private static void kthSmallestHelper(TreeNode node, int k, int[] result) {
        if (node == null) return;
        
        kthSmallestHelper(node.left, k, result);
        
        result[0]++; // Increment count
        if (result[0] == k) {
            result[1] = node.val;
            return;
        }
        
        kthSmallestHelper(node.right, k, result);
    }
    
    // AVL Tree - self-balancing BST
    // Balance factor = height(left) - height(right), kept between -1 and 1
    // Rotations: LL→right, RR→left, LR→left then right, RL→right then left
    // Time: O(log n) for all ops, Space: O(log n)
    
    private static int height(TreeNode node) {
        return node == null ? 0 : node.height;
    }
    
    private static int getBalance(TreeNode node) {
        return node == null ? 0 : height(node.left) - height(node.right);
    }
    
    private static TreeNode rightRotate(TreeNode y) {
        TreeNode x = y.left;
        TreeNode T2 = x.right;
        
        // Perform rotation
        x.right = y;
        y.left = T2;
        
        // Update heights
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        
        return x; // New root
    }
    
    private static TreeNode leftRotate(TreeNode x) {
        TreeNode y = x.right;
        TreeNode T2 = y.left;
        
        // Perform rotation
        y.left = x;
        x.right = T2;
        
        // Update heights
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        
        return y; // New root
    }
    
    /**
     * AVL INSERT - Insert and rebalance
     * 
     * Time: O(log n), Space: O(log n)
     */
    public static TreeNode insertAVL(TreeNode node, int val) {
        // Standard BST insertion
        if (node == null) return new TreeNode(val);
        
        if (val < node.val) {
            node.left = insertAVL(node.left, val);
        } else if (val > node.val) {
            node.right = insertAVL(node.right, val);
        } else {
            return node; // Duplicates not allowed
        }
        
        // Update height
        node.height = 1 + Math.max(height(node.left), height(node.right));
        
        // Get balance factor
        int balance = getBalance(node);
        
        // Left-Left Case
        if (balance > 1 && val < node.left.val) {
            return rightRotate(node);
        }
        
        // Right-Right Case
        if (balance < -1 && val > node.right.val) {
            return leftRotate(node);
        }
        
        // Left-Right Case
        if (balance > 1 && val > node.left.val) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }
        
        // Right-Left Case
        if (balance < -1 && val < node.right.val) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }
        
        return node;
    }
    
    /**
     * Check if tree is balanced
     * Time: O(n), Space: O(h)
     */
    public static boolean isBalanced(TreeNode root) {
        return checkHeight(root) != -1;
    }
    
    private static int checkHeight(TreeNode node) {
        if (node == null) return 0;
        
        int leftHeight = checkHeight(node.left);
        if (leftHeight == -1) return -1;
        
        int rightHeight = checkHeight(node.right);
        if (rightHeight == -1) return -1;
        
        if (Math.abs(leftHeight - rightHeight) > 1) return -1;
        
        return Math.max(leftHeight, rightHeight) + 1;
    }
    
    // Validate BST - check if tree satisfies BST property
    // Time: O(n), Space: O(h)
    public static boolean isValidBST(TreeNode root) {
        return isValidBSTHelper(root, null, null);
    }
    
    private static boolean isValidBSTHelper(TreeNode node, Integer min, Integer max) {
        if (node == null) return true;
        
        if ((min != null && node.val <= min) || (max != null && node.val >= max)) {
            return false;
        }
        
        return isValidBSTHelper(node.left, min, node.val) &&
               isValidBSTHelper(node.right, node.val, max);
    }
    
    /**
     * TREE HEIGHT/DEPTH
     * Time: O(n), Space: O(h)
     */
    public static int maxDepth(TreeNode root) {
        if (root == null) return 0;
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }
    
    /**
     * DIAMETER OF TREE - longest path between any two nodes
     * Time: O(n), Space: O(h)
     */
    public static int diameter(TreeNode root) {
        int[] max = new int[1];
        diameterHelper(root, max);
        return max[0];
    }
    
    private static int diameterHelper(TreeNode node, int[] max) {
        if (node == null) return 0;
        
        int left = diameterHelper(node.left, max);
        int right = diameterHelper(node.right, max);
        
        max[0] = Math.max(max[0], left + right);
        
        return 1 + Math.max(left, right);
    }
    
    // Build BST from array
    public static TreeNode buildBST(int[] values) {
        TreeNode root = null;
        for (int val : values) {
            root = insert(root, val);
        }
        return root;
    }
    
    // Print tree structure
    public static void printTree(TreeNode root) {
        printTreeHelper(root, "", true);
    }
    
    private static void printTreeHelper(TreeNode node, String prefix, boolean isRoot) {
        if (node == null) return;
        
        System.out.println(prefix + (isRoot ? "└── " : "├── ") + node.val);
        
        if (node.left != null || node.right != null) {
            if (node.right != null) {
                printTreeHelper(node.right, prefix + (isRoot ? "    " : "│   "), false);
            }
            if (node.left != null) {
                printTreeHelper(node.left, prefix + (isRoot ? "    " : "│   "), false);
            }
        }
    }
    
    // ═══════════════════════════════════════════════════════════════════════════
    // TEST CASES
    // ═══════════════════════════════════════════════════════════════════════════
    
    public static void main(String[] args) {
        TestHelper.printHeader("MODULE 4: TREES - BST & AVL");
        
        testBSTOperations();
        testTraversals();
        testBSTProblems();
        testAVLTree();
        
        TestHelper.printSummary();
    }
    
    private static void testBSTOperations() {
        TestHelper.printSubheader("BST Operations");
        
        TreeNode root = buildBST(new int[]{50, 30, 70, 20, 40, 60, 80});
        
        System.out.println("\n🌳 BST Structure:");
        printTree(root);
        
        TestHelper.test("Search 40", true, search(root, 40));
        TestHelper.test("Search 90", false, search(root, 90));
        
        TestHelper.test("Valid BST", true, isValidBST(root));
        TestHelper.test("Tree Height", 3, maxDepth(root));
    }
    
    private static void testTraversals() {
        TestHelper.printSubheader("Tree Traversals");
        
        TreeNode root = buildBST(new int[]{50, 30, 70, 20, 40, 60, 80});
        
        List<Integer> inorder = inorderTraversal(root);
        System.out.println("   Inorder:   " + inorder);
        TestHelper.test("Inorder (sorted)", 
                       Arrays.asList(20, 30, 40, 50, 60, 70, 80), inorder);
        
        List<Integer> preorder = preorderTraversal(root);
        System.out.println("   Preorder:  " + preorder);
        
        List<Integer> postorder = postorderTraversal(root);
        System.out.println("   Postorder: " + postorder);
        
        List<List<Integer>> levels = levelOrder(root);
        System.out.println("   Level Order: " + levels);
    }
    
    private static void testBSTProblems() {
        TestHelper.printSubheader("Practice Problems");
        
        TreeNode root = buildBST(new int[]{50, 30, 70, 20, 40, 60, 80});
        
        TreeNode lca = lowestCommonAncestor(root, 20, 40);
        TestHelper.test("LCA(20, 40)", 30, lca != null ? lca.val : -1);
        
        TestHelper.test("3rd smallest", 40, kthSmallest(root, 3));
        TestHelper.test("5th smallest", 60, kthSmallest(root, 5));
        
        TestHelper.test("Diameter", 5, diameter(root));
    }
    
    private static void testAVLTree() {
        TestHelper.printSubheader("AVL Tree (Self-Balancing)");
        
        TreeNode avlRoot = null;
        int[] values = {10, 20, 30, 40, 50, 25};
        
        System.out.println("\n🌳 Building AVL Tree with: " + Arrays.toString(values));
        for (int val : values) {
            avlRoot = insertAVL(avlRoot, val);
        }
        
        System.out.println("\n🌳 AVL Tree Structure (Balanced):");
        printTree(avlRoot);
        
        TestHelper.test("AVL is balanced", true, isBalanced(avlRoot));
        TestHelper.test("AVL is valid BST", true, isValidBST(avlRoot));
        
        // Compare with unbalanced BST
        TreeNode unbalanced = buildBST(values);
        System.out.println("\n🌳 Regular BST (May be unbalanced):");
        printTree(unbalanced);
        
        System.out.println("\n📊 Height Comparison:");
        System.out.println("   AVL Height: " + maxDepth(avlRoot));
        System.out.println("   BST Height: " + maxDepth(unbalanced));
    }
}

/*
 * TREE PATTERNS SUMMARY:
 * =====================
 * 
 * TRAVERSAL PATTERNS:
 * - Inorder (L-Root-R): Sorted order for BST
 * - Preorder (Root-L-R): Tree copying, prefix notation
 * - Postorder (L-R-Root): Tree deletion, postfix notation
 * - Level Order (BFS): Level-by-level, shortest path
 * 
 * BST PROPERTIES:
 * - Fast search, insert, delete: O(log n) average
 * - Worst case O(n) if unbalanced
 * - Inorder gives sorted sequence
 * 
 * AVL TREES:
 * - Guaranteed O(log n) operations
 * - Balance factor: height(left) - height(right) ∈ {-1, 0, 1}
 * - Four rotation types for rebalancing
 * 
 * COMMON TREE PROBLEMS:
 * - Path problems → DFS/Backtracking
 * - Level problems → BFS
 * - BST problems → Exploit ordering property
 * - Balanced tree → Check heights recursively
 * 
 * CONNECTION TO OTHER MODULES:
 * - Heaps (Module 5): Special tree structure
 * - Graphs (Module 8): Trees are acyclic graphs
 * - DP (Module 7): Tree DP problems
 * 
 * NEXT MODULE:
 * ===========
 * Module 5: Heaps - Priority queue implementation
 */
