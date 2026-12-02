package utils

class UnionFind(size: Int) {
    private val parent = IntArray(size) { it }  // Each element is its own parent initially
    private val rank = IntArray(size)            // Used for optimization

    // Find the root/representative of the group
    fun find(x: Int): Int {
        if (parent[x] != x) {
            parent[x] = find(parent[x])  // Path compression optimization
        }
        return parent[x]
    }

    // Merge two groups
    fun union(x: Int, y: Int) {
        val rootX = find(x)
        val rootY = find(y)

        if (rootX == rootY) return  // Already in same group

        // Union by rank optimization
        if (rank[rootX] < rank[rootY]) {
            parent[rootX] = rootY
        } else if (rank[rootX] > rank[rootY]) {
            parent[rootY] = rootX
        } else {
            parent[rootY] = rootX
            rank[rootX]++
        }
    }

    // Check if two elements are in same group
    fun connected(x:  Int, y: Int): Boolean {
        return find(x) == find(y)
    }
}