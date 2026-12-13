import java.util.*;

class Solution {
    
    int[] parent, size;

    int find(int x) {
        if (parent[x] != x)
            parent[x] = find(parent[x]);

        return parent[x];
    }

    public boolean[] friendRequests(
            int n,
            int[][] restrictions,
            int[][] requests) {
        parent = new int[n];
        size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = find(requests[i][0]);
            int v = find(requests[i][1]);

            if (u == v) {
                ans[i] = true;
                continue;
            }

            boolean valid = true;

            for (int[] r : restrictions) {
                int a = find(r[0]);
                int b = find(r[1]);

                if ((a == u && b == v) ||
                        (a == v && b == u)) {
                    valid = false;
                    break;
                }
            }

            ans[i] = valid;

            if (valid) {
                if (size[u] < size[v]) {
                    int temp = u;
                    u = v;
                    v = temp;
                }

                parent[v] = u;
                size[u] += size[v];
            }
        }

        return ans;
    }
}