package algorithms.graph;

import java.util.*;

public class CycleDetectionUndirected {

    // Helper class to store (node, parent) pairs for BFS traversal
    static class NodePair {
        int node;
        int parent;
        NodePair(int node, int parent) {
            this.node = node;
            this.parent = parent;
        }
    }

    // ==========================================
    // METHOD 1: Breadth-First Search (BFS)
    // ==========================================
    public boolean hasCycleBFS(int V, List<List<Integer>> adj) {
        boolean[] visited = new boolean[V];
        
        // Handle disconnected graph components
        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                if (bfsCheck(i, adj, visited)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean bfsCheck(int src, List<List<Integer>> adj, boolean[] visited) {
        Queue<NodePair> queue = new LinkedList<>();
        
        // Start BFS with no parent (-1)
        visited[src] = true;
        queue.add(new NodePair(src, -1));

        while (!queue.isEmpty()) {
            NodePair current = queue.poll();
            int node = current.node;
            int parent = current.parent;

            for (int neighbor : adj.get(node)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(new NodePair(neighbor, node));
                } 
                // If adjacent node is visited and not the parent, a cycle exists
                else if (neighbor != parent) {
                    return true;
                }
            }
        }
        return false;
    }

    // ==========================================
    // METHOD 2: Depth-First Search (DFS)
    // ==========================================
    public boolean hasCycleDFS(int V, List<List<Integer>> adj) {
        boolean[] visited = new boolean[V];
        
        // Handle disconnected graph components
        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                if (dfsCheck(i, -1, adj, visited)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfsCheck(int node, int parent, List<List<Integer>> adj, boolean[] visited) {
        visited[node] = true;

        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                if (dfsCheck(neighbor, node, adj, visited)) {
                    return true;
                }
            } 
            // If adjacent node is visited and not the parent, a cycle exists
            else if (neighbor != parent) {
                return true;
            }
        }
        return false;
    }

    // ==========================================
    // METHOD 3: Disjoint Set Union (DSU / Union-Find)
    // ==========================================
    static class DisjointSet {
        int[] parent;
        int[] rank;

        public DisjointSet(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i; // Every node is its own parent initially
            }
        }

        // Find standard path compression representation
        public int find(int i) {
            if (parent[i] == i) {
                return i;
            }
            return parent[i] = find(parent[i]); 
        }

        // Union by rank
        public boolean union(int i, int j) {
            int rootI = find(i);
            int rootJ = find(j);

            // If roots match, they belong to the same component -> Cycle Detected!
            if (rootI == rootJ) {
                return true; 
            }

            if (rank[rootI] < rank[rootJ]) {
                parent[rootI] = rootJ;
            } else if (rank[rootI] > rank[rootJ]) {
                parent[rootJ] = rootI;
            } else {
                parent[rootJ] = rootI;
                rank[rootI]++;
            }
            return false;
        }
    }

    // Edge list representation required for standard DSU execution
    public boolean hasCycleDSU(int V, int[][] edges) {
        DisjointSet dsu = new DisjointSet(V);

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            // If union returns true, it means u and v were already connected
            if (dsu.union(u, v)) {
                return true;
            }
        }
        return false;
    }

    // ==========================================
    // Main Driver Code
    // ==========================================
    public static void main(String[] args) {
        int V = 4;
        
        // 1. Build Adjacency List for BFS and DFS
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
        
        // Define a cyclic graph: 0-1, 1-2, 2-3, 3-0
        int[][] edges = { {0, 1}, {1, 2}, {2, 3}, {3, 0} };
        
        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }

        CycleDetectionUndirected detector = new CycleDetectionUndirected();

        System.out.println("Cycle detected using BFS: " + detector.hasCycleBFS(V, adj));
        System.out.println("Cycle detected using DFS: " + detector.hasCycleDFS(V, adj));
        System.out.println("Cycle detected using DSU: " + detector.hasCycleDSU(V, edges));
    }
}
