
class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

        int[] parent = new int[n];
        int[] rank = new int[n];

        // Initially, every person is in their own group
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        // Process each friend request
        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = find(parent, u);
            int rootV = find(parent, v);

            // Already in the same group
            if (rootU == rootV) {
                result[i] = true;
                continue;
            }

            boolean canBeFriends = true;

            // Check all restrictions
            for (int[] restriction : restrictions) {

                int x = find(parent, restriction[0]);
                int y = find(parent, restriction[1]);

                // Would merging these groups violate a restriction?
                if ((x == rootU && y == rootV) ||
                    (x == rootV && y == rootU)) {

                    canBeFriends = false;
                    break;
                }
            }

            if (canBeFriends) {
                union(parent, rank, rootU, rootV);
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }

    // Find with path compression
    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }

    // Union by rank
    private void union(int[] parent, int[] rank, int x, int y) {

        int rootX = find(parent, x);
        int rootY = find(parent, y);

        if (rootX == rootY) return;

        if (rank[rootX] < rank[rootY]) {
            parent[rootX] = rootY;
        } 
        else if (rank[rootX] > rank[rootY]) {
            parent[rootY] = rootX;
        } 
        else {
            parent[rootY] = rootX;
            rank[rootX]++;
        }
    }
}
