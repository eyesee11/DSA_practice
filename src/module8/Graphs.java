package module8;

import utils.TestHelper;
import java.util.*;

/**
 * MODULE 8: GRAPHS (Lectures 61-74)
 * 
 * GRAPH: Collection of vertices and edges
 * - Directed/Undirected
 * - Weighted/Unweighted
 * - Cyclic/Acyclic
 * 
 * REPRESENTATIONS:
 * 1. Adjacency Matrix: O(V²) space, O(1) edge lookup
 * 2. Adjacency List: O(V+E) space, O(degree) edge lookup
 * 
 * ALGORITHMS COVERED:
 * - BFS & DFS Traversal
 * - Cycle Detection
 * - Shortest Path: Dijkstra, Bellman-Ford
 * - MST: Prim's, Kruskal's
 * - Topological Sort
 * 
 * PATTERN CONNECTION:
 * - Trees (Module 4) → Special case of graph
 * - Backtracking (Module 3) → DFS exploration
 * - Heaps (Module 5) → Dijkstra, Prim's use priority queue
 * - DP (Module 6) → Bellman-Ford uses DP
 * 
 * @author DSA Course
 */
public class Graphs {
    
    // Graph representation using adjacency list
    static class Graph {
        int V; // Number of vertices
        List<List<Integer>> adj; // Adjacency list
        
        Graph(int v) {
            V = v;
            adj = new ArrayList<>();
            for (int i = 0; i < V; i++) {
                adj.add(new ArrayList<>());
            }
        }
        
        void addEdge(int u, int v) {
            adj.get(u).add(v);
            adj.get(v).add(u); // For undirected graph
        }
        
        void addDirectedEdge(int u, int v) {
            adj.get(u).add(v);
        }
    }
    
    static class WeightedGraph {
        int V;
        List<List<Edge>> adj;
        
        WeightedGraph(int v) {
            V = v;
            adj = new ArrayList<>();
            for (int i = 0; i < V; i++) {
                adj.add(new ArrayList<>());
            }
        }
        
        void addEdge(int u, int v, int weight) {
            adj.get(u).add(new Edge(v, weight));
            adj.get(v).add(new Edge(u, weight));
        }
    }
    
    static class Edge {
        int dest, weight;
        Edge(int d, int w) { dest = d; weight = w; }
    }
    
    // BFS - level by level traversal using queue
    // Time: O(V + E), Space: O(V)
    // Use for: shortest path in unweighted graph
    public static List<Integer> BFS(Graph graph, int start) {
        List<Integer> result = new ArrayList<>();
        boolean[] visited = new boolean[graph.V];
        Queue<Integer> queue = new LinkedList<>();
        
        visited[start] = true;
        queue.offer(start);
        
        while (!queue.isEmpty()) {
            int vertex = queue.poll();
            result.add(vertex);
            
            for (int neighbor : graph.adj.get(vertex)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.offer(neighbor);
                }
            }
        }
        
        return result;
    }
    
    /**
     * Shortest path in unweighted graph using BFS
     */
    public static int shortestPath(Graph graph, int start, int end) {
        if (start == end) return 0;
        
        boolean[] visited = new boolean[graph.V];
        Queue<int[]> queue = new LinkedList<>(); // [vertex, distance]
        
        visited[start] = true;
        queue.offer(new int[]{start, 0});
        
        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int vertex = current[0];
            int dist = current[1];
            
            for (int neighbor : graph.adj.get(vertex)) {
                if (neighbor == end) return dist + 1;
                
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.offer(new int[]{neighbor, dist + 1});
                }
            }
        }
        
        return -1; // No path
    }
    
    // DFS - go deep first using recursion/stack
    // Time: O(V + E), Space: O(V)
    // Use for: cycle detection, topological sort, connected components
    public static List<Integer> DFS(Graph graph, int start) {
        List<Integer> result = new ArrayList<>();
        boolean[] visited = new boolean[graph.V];
        DFSHelper(graph, start, visited, result);
        return result;
    }
    
    private static void DFSHelper(Graph graph, int vertex, 
                                  boolean[] visited, List<Integer> result) {
        visited[vertex] = true;
        result.add(vertex);
        
        for (int neighbor : graph.adj.get(vertex)) {
            if (!visited[neighbor]) {
                DFSHelper(graph, neighbor, visited, result);
            }
        }
    }
    
    // Cycle detection in undirected graph using DFS
    // Time: O(V + E), Space: O(V)
    public static boolean hasCycleUndirected(Graph graph) {
        boolean[] visited = new boolean[graph.V];
        
        for (int i = 0; i < graph.V; i++) {
            if (!visited[i]) {
                if (hasCycleUndirectedDFS(graph, i, visited, -1)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private static boolean hasCycleUndirectedDFS(Graph graph, int vertex,
                                                 boolean[] visited, int parent) {
        visited[vertex] = true;
        
        for (int neighbor : graph.adj.get(vertex)) {
            if (!visited[neighbor]) {
                if (hasCycleUndirectedDFS(graph, neighbor, visited, vertex)) {
                    return true;
                }
            } else if (neighbor != parent) {
                return true; // Back edge found
            }
        }
        
        return false;
    }
    
    /**
     * Detect cycle in DIRECTED graph using DFS
     */
    public static boolean hasCycleDirected(Graph graph) {
        boolean[] visited = new boolean[graph.V];
        boolean[] recStack = new boolean[graph.V];
        
        for (int i = 0; i < graph.V; i++) {
            if (hasCycleDirectedDFS(graph, i, visited, recStack)) {
                return true;
            }
        }
        return false;
    }
    
    private static boolean hasCycleDirectedDFS(Graph graph, int vertex,
                                               boolean[] visited, boolean[] recStack) {
        if (recStack[vertex]) return true; // Back edge
        if (visited[vertex]) return false;
        
        visited[vertex] = true;
        recStack[vertex] = true;
        
        for (int neighbor : graph.adj.get(vertex)) {
            if (hasCycleDirectedDFS(graph, neighbor, visited, recStack)) {
                return true;
            }
        }
        
        recStack[vertex] = false;
        return false;
    }
    
    // Dijkstra - shortest path from source (greedy, no negative weights)
    // Always expand nearest unvisited vertex
    // Time: O((V + E) log V) with min-heap, Space: O(V)
    public static int[] dijkstra(WeightedGraph graph, int src) {
        int[] dist = new int[graph.V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;
        
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        pq.offer(new int[]{src, 0}); // [vertex, distance]
        
        boolean[] visited = new boolean[graph.V];
        
        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int u = current[0];
            
            if (visited[u]) continue;
            visited[u] = true;
            
            for (Edge edge : graph.adj.get(u)) {
                int v = edge.dest;
                int weight = edge.weight;
                
                if (dist[u] + weight < dist[v]) {
                    dist[v] = dist[u] + weight;
                    pq.offer(new int[]{v, dist[v]});
                }
            }
        }
        
        return dist;
    }
    
    // Bellman-Ford - works with negative weights, detects negative cycles
    // DP: relax all edges V-1 times
    // Time: O(VE), Space: O(V)
    public static int[] bellmanFord(List<DirectedEdge> edges, int V, int src) {
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;
        
        // Relax all edges V-1 times
        for (int i = 0; i < V - 1; i++) {
            for (DirectedEdge edge : edges) {
                if (dist[edge.src] != Integer.MAX_VALUE &&
                    dist[edge.src] + edge.weight < dist[edge.dest]) {
                    dist[edge.dest] = dist[edge.src] + edge.weight;
                }
            }
        }
        
        // Check for negative cycles
        for (DirectedEdge edge : edges) {
            if (dist[edge.src] != Integer.MAX_VALUE &&
                dist[edge.src] + edge.weight < dist[edge.dest]) {
                System.out.println("Graph contains negative cycle");
                return null;
            }
        }
        
        return dist;
    }
    
    // Prim's MST - greedy, always add min edge connecting tree to non-tree
    // Time: O((V + E) log V), Space: O(V)
    public static int primMST(WeightedGraph graph) {
        boolean[] inMST = new boolean[graph.V];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
    vertex, weight]
        
        int totalWeight = 0;
        pq.offer(new int[]{0, 0}); // Start from vertex 0
        
        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int u = current[0];
            int weight = current[1];
            
            if (inMST[u]) continue;
            
            inMST[u] = true;
            totalWeight += weight;
            
            for (Edge edge : graph.adj.get(u)) {
                if (!inMST[edge.dest]) {
                    pq.offer(new int[]{edge.dest, edge.weight});
                }
            }
        }
        
        return totalWeight;
    }
    
    // Kruskal's MST - sort edges, add if no cycle (uses union-find)
    // Time: O(E log E), Space: O(V)
    static class UnionFind {
        int[] parent, rank;
        
        UnionFind(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }
        
        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]); // Path compression
            }
            return parent[x];
        }
        
        boolean union(int x, int y) {
            int px = find(x), py = find(y);
            if (px == py) return false;
            
            // Union by rank
            if (rank[px] < rank[py]) {
                parent[px] = py;
            } else if (rank[px] > rank[py]) {
                parent[py] = px;
            } else {
                parent[py] = px;
                rank[px]++;
            }
            return true;
        }
    }
    
    public static int kruskalMST(int V, List<DirectedEdge> edges) {
        Collections.sort(edges, (a, b) -> a.weight - b.weight);
        
        UnionFind uf = new UnionFind(V);
        int totalWeight = 0;
        int edgesUsed = 0;
        
        for (DirectedEdge edge : edges) {
            if (uf.union(edge.src, edge.dest)) {
                totalWeight += edge.weight;
                edgesUsed++;
                if (edgesUsed == V - 1) break;
            }
        }
        
        return totalWeight;
    }
    
    // Topological sort - linear ordering for DAG (DFS based)
    // Time: O(V + E), Space: O(V)
    public static List<Integer> topologicalSort(Graph graph) {
        Stack<Integer> stack = new Stack<>();
        boolean[] visited = new boolean[graph.V];
        
        for (int i = 0; i < graph.V; i++) {
            if (!visited[i]) {
                topologicalSortDFS(graph, i, visited, stack);
            }
        }
        
        List<Integer> result = new ArrayList<>();
        while (!stack.isEmpty()) {
            result.add(stack.pop());
        }
        return result;
    }
    
    private static void topologicalSortDFS(Graph graph, int vertex,
                                          boolean[] visited, Stack<Integer> stack) {
        visited[vertex] = true;
        
        for (int neighbor : graph.adj.get(vertex)) {
            if (!visited[neighbor]) {
                topologicalSortDFS(graph, neighbor, visited, stack);
            }
        }
        
        stack.push(vertex);
    }
    
    // Count islands in 2D grid (1=land, 0=water) - each is a connected component
    // Time: O(rows × cols), Space: O(rows × cols)
    public static int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        
        int count = 0;
        int rows = grid.length, cols = grid[0].length;
        
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == '1') {
                    count++;
                    dfsIsland(grid, i, j);
                }
            }
        }
        
        return count;
    }
    
    private static void dfsIsland(char[][] grid, int i, int j) {
        if (i < 0 || i >= grid.length || j < 0 || j >= grid[0].length ||
            grid[i][j] == '0') {
            return;
        }
        
        grid[i][j] = '0'; // Mark visited
        
        dfsIsland(grid, i + 1, j);
        dfsIsland(grid, i - 1, j);
        dfsIsland(grid, i, j + 1);
        dfsIsland(grid, i, j - 1);
    }
    
    // ═══════════════════════════════════════════════════════════════════════════
    // TEST CASES
    // ═══════════════════════════════════════════════════════════════════════════
    
    public static void main(String[] args) {
        TestHelper.printHeader("MODULE 8: GRAPHS");
        
        testTraversal();
        testCycleDetection();
        testShortestPath();
        testMST();
        testIslands();
        
        TestHelper.printSummary();
    }
    
    private static void testTraversal() {
        TestHelper.printSubheader("Graph Traversal - BFS & DFS");
        
        Graph g = new Graph(7);
        g.addEdge(0, 1); g.addEdge(0, 2);
        g.addEdge(1, 3); g.addEdge(1, 4);
        g.addEdge(2, 5); g.addEdge(2, 6);
        
        List<Integer> bfs = BFS(g, 0);
        System.out.println("   BFS from 0: " + bfs);
        TestHelper.test("BFS starts with 0", 0, (int)bfs.get(0));
        
        List<Integer> dfs = DFS(g, 0);
        System.out.println("   DFS from 0: " + dfs);
        TestHelper.test("DFS starts with 0", 0, (int)dfs.get(0));
        
        int dist = shortestPath(g, 0, 6);
        TestHelper.test("Shortest path 0→6", 2, dist);
    }
    
    private static void testCycleDetection() {
        TestHelper.printSubheader("Cycle Detection");
        
        Graph undirected = new Graph(4);
        undirected.addEdge(0, 1);
        undirected.addEdge(1, 2);
        undirected.addEdge(2, 3);
        undirected.addEdge(3, 0); // Creates cycle
        
        TestHelper.test("Undirected graph has cycle", true, 
                       hasCycleUndirected(undirected));
        
        Graph dag = new Graph(4);
        dag.addDirectedEdge(0, 1);
        dag.addDirectedEdge(0, 2);
        dag.addDirectedEdge(1, 2);
        dag.addDirectedEdge(2, 3);
        
        TestHelper.test("DAG has no cycle", false, hasCycleDirected(dag));
    }
    
    private static void testShortestPath() {
        TestHelper.printSubheader("Shortest Path - Dijkstra & Bellman-Ford");
        
        WeightedGraph wg = new WeightedGraph(5);
        wg.addEdge(0, 1, 4);
        wg.addEdge(0, 2, 1);
        wg.addEdge(2, 1, 2);
        wg.addEdge(1, 3, 1);
        wg.addEdge(2, 3, 5);
        wg.addEdge(3, 4, 3);
        
        int[] dist = dijkstra(wg, 0);
        System.out.println("   Dijkstra from 0: " + Arrays.toString(dist));
        TestHelper.test("Dijkstra: 0→4", 7, dist[4]);
    }
    
    private static void testMST() {
        TestHelper.printSubheader("Minimum Spanning Tree");
        
        WeightedGraph g = new WeightedGraph(4);
        g.addEdge(0, 1, 10);
        g.addEdge(0, 2, 6);
        g.addEdge(0, 3, 5);
        g.addEdge(1, 3, 15);
        g.addEdge(2, 3, 4);
        
        int primWeight = primMST(g);
        TestHelper.test("Prim's MST", 19, primWeight);
        
        List<DirectedEdge> edges = new ArrayList<>();
        edges.add(new DirectedEdge(0, 1, 10));
        edges.add(new DirectedEdge(0, 2, 6));
        edges.add(new DirectedEdge(0, 3, 5));
        edges.add(new DirectedEdge(1, 3, 15));
        edges.add(new DirectedEdge(2, 3, 4));
        
        int kruskalWeight = kruskalMST(4, edges);
        TestHelper.test("Kruskal's MST", 19, kruskalWeight);
    }
    
    private static void testIslands() {
        TestHelper.printSubheader("Number of Islands");
        
        char[][] grid = {
            {'1', '1', '0', '0', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '1', '0', '0'},
            {'0', '0', '0', '1', '1'}
        };
        
        TestHelper.test("Number of Islands", 3, numIslands(grid));
    }
}

// Quick reference:
// BFS: queue, level-order, shortest path (unweighted)
// DFS: stack/recursion, cycle detection, topological sort
// Dijkstra: no negative weights, O((V+E) log V) | Bellman-Ford: handles negative, O(VE)
// MST: Prim's with heap O((V+E) log V) | Kruskal's with union-find O(E log E)
